package com.imcloud.imserver.service;

import com.imcloud.immessage.entity.Message;
import com.imcloud.imserver.netty.WebSocketServerHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class OfflineMessageService {

    private static final String OFFLINE_MSG_PREFIX = "offline:msg:";
    private static final String USER_ONLINE_STATUS = "user:online:";

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public void saveOfflineMessage(Long userId, Message message) {
        String key = OFFLINE_MSG_PREFIX + userId;
        redisTemplate.opsForList().rightPush(key, message);
        // 保留7天
        redisTemplate.expire(key, 7, TimeUnit.DAYS);
        log.info("Offline message saved for user: {}", userId);
    }

    public List<Message> getOfflineMessages(Long userId) {
        String key = OFFLINE_MSG_PREFIX + userId;
        List<Object> messages = redisTemplate.opsForList().range(key, 0, -1);
        if (messages != null && !messages.isEmpty()) {
            // 清除离线消息
            redisTemplate.delete(key);
            List<Message> result = new ArrayList<>();
            for (Object obj : messages) {
                if (obj instanceof Message) {
                    result.add((Message) obj);
                }
            }
            return result;
        }
        return new ArrayList<>();
    }

    public boolean isUserOnline(Long userId) {
        Object status = redisTemplate.opsForValue().get(USER_ONLINE_STATUS + userId);
        return status != null && "1".equals(status.toString());
    }

    public void setUserOnline(Long userId, boolean online) {
        if (online) {
            redisTemplate.opsForValue().set(USER_ONLINE_STATUS + userId, "1", 24, TimeUnit.HOURS);
        } else {
            redisTemplate.delete(USER_ONLINE_STATUS + userId);
        }
    }

    public void pushWhenOnline(Long userId, Message message) {
        if (isUserOnline(userId)) {
            WebSocketServerHandler.sendToUser(userId, message.toString());
        } else {
            saveOfflineMessage(userId, message);
        }
    }
}
