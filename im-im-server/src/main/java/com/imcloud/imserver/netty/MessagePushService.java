package com.imcloud.imserver.netty;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class MessagePushService {

    public void pushToUser(Long userId, String message) {
        WebSocketServerHandler.sendToUser(userId, message);
        log.info("Push message to user {}: {}", userId, message);
    }
}
