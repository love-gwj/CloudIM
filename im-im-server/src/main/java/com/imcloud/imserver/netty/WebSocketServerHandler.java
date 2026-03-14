package com.imcloud.imserver.netty;

import io.netty.channel.*;
import io.netty.handler.codec.http.*;
import io.netty.handler.codec.http.websocketx.*;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import io.netty.util.CharsetUtil;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
public class WebSocketServerHandler extends SimpleChannelInboundHandler<Object> {

    private static final ConcurrentHashMap<Long, Channel> CHANNELS = new ConcurrentHashMap<>();
    private static final ConcurrentMap<String, MessageAck> PENDING_ACKS = new ConcurrentHashMap<>();
    private WebSocketServerHandshaker handshaker;
    private ScheduledFuture<?> heartbeatFuture;
    private Long userId;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private MessagePushService messagePushService;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, Object msg) throws Exception {
        if (msg instanceof FullHttpRequest) {
            handleHttpRequest(ctx, (FullHttpRequest) msg);
        } else if (msg instanceof WebSocketFrame) {
            handleWebSocketFrame(ctx, (WebSocketFrame) msg);
        }
    }

    private void handleHttpRequest(ChannelHandlerContext ctx, FullHttpRequest req) {
        String uri = req.uri();
        if (!uri.contains("ws")) {
            ctx.channel().close();
            return;
        }
        WebSocketServerHandshakerFactory factory = new WebSocketServerHandshakerFactory(
            "ws://localhost:8888/ws", null, true);
        handshaker = factory.newHandshaker(req);
        if (handshaker == null) {
            WebSocketServerHandshakerFactory.sendUnsupportedVersionResponse(ctx.channel());
        } else {
            handshaker.handshake(ctx.channel(), req);
        }
    }

    private void handleWebSocketFrame(ChannelHandlerContext ctx, WebSocketFrame frame) {
        if (frame instanceof TextWebSocketFrame) {
            String text = ((TextWebSocketFrame) frame).text();
            handleTextMessage(ctx, text);
        } else if (frame instanceof PingWebSocketFrame) {
            ctx.channel().writeAndFlush(new PongWebSocketFrame(frame.content().retain()));
        } else if (frame instanceof PongWebSocketFrame) {
            log.debug("Received pong from client");
        }
    }

    private void handleTextMessage(ChannelHandlerContext ctx, String text) {
        log.info("Received: {}", text);
        // 处理消息ACK确认
        if (text.contains("\"type\":\"ack\"")) {
            handleAck(text);
            return;
        }
        ctx.channel().writeAndFlush(new TextWebSocketFrame("{\"code\":0,\"msg\":\"ok\"}"));
    }

    private void handleAck(String text) {
        // 解析消息ID，从待确认列表中移除
        log.debug("Message ACK received: {}", text);
    }

    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        if (evt instanceof IdleStateEvent) {
            IdleStateEvent event = (IdleStateEvent) evt;
            if (event.state() == IdleState.READER_IDLE) {
                log.info("Client idle, closing connection");
                ctx.close();
            } else if (event.state() == IdleState.WRITER_IDLE) {
                // 发送心跳
                ctx.channel().writeAndFlush(new PingWebSocketFrame());
            }
        }
        super.userEventTriggered(ctx, evt);
    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        log.info("Channel active: {}", ctx.channel());
        // 启动心跳定时任务
        heartbeatFuture = ctx.executor().scheduleAtFixedRate(() -> {
            if (ctx.channel().isActive()) {
                ctx.channel().writeAndFlush(new PingWebSocketFrame());
            }
        }, 30, 30, TimeUnit.SECONDS);
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        log.info("Channel inactive: {}", ctx.channel());
        if (heartbeatFuture != null) {
            heartbeatFuture.cancel(true);
        }
        if (userId != null) {
            CHANNELS.remove(userId);
        }
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        log.error("Exception caught", cause);
        ctx.close();
    }

    public static void sendToUser(Long userId, String message, String messageId) {
        Channel channel = CHANNELS.get(userId);
        if (channel != null && channel.isActive()) {
            channel.writeAndFlush(new TextWebSocketFrame(message));
            // 记录待确认消息
            if (messageId != null) {
                PENDING_ACKS.put(messageId, new MessageAck(messageId, System.currentTimeMillis()));
            }
        }
    }

    public static void sendToUser(Long userId, String message) {
        sendToUser(userId, message, null);
    }

    @Data
    private static class MessageAck {
        private String messageId;
        private long timestamp;

        public MessageAck(String messageId, long timestamp) {
            this.messageId = messageId;
            this.timestamp = timestamp;
        }
    }
}
