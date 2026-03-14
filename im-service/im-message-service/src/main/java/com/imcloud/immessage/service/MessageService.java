package com.imcloud.immessage.service;

import com.imcloud.immessage.entity.Message;
import com.imcloud.immessage.mapper.MessageMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import static com.imcloud.imcommon.constant.IMConstants.MQ_TOPIC_MESSAGE;

@Service
@RequiredArgsConstructor
public class MessageService extends ServiceImpl<MessageMapper, Message> {

    private final MessageMapper messageMapper;
    private final RocketMQTemplate rocketMQTemplate;

    public Message sendMessage(Message message) {
        message.setTimestamp(System.currentTimeMillis());
        message.setStatus(1);
        messageMapper.insert(message);
        
        rocketMQTemplate.asyncSend(MQ_TOPIC_MESSAGE, MessageBuilder.withPayload(message).build(), null);
        
        return message;
    }

    public void saveMessage(Message message) {
        messageMapper.insert(message);
    }
}
