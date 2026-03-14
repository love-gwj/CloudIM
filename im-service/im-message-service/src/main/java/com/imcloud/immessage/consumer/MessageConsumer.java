package com.imcloud.immessage.consumer;

import com.imcloud.immessage.entity.Message;
import com.imcloud.immessage.service.MessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

import static com.imcloud.imcommon.constant.IMConstants.MQ_TOPIC_MESSAGE;

@Slf4j
@Component
@RocketMQMessageListener(topic = MQ_TOPIC_MESSAGE, consumerGroup = MQ_GROUP_MESSAGE)
@RequiredArgsConstructor
public class MessageConsumer implements RocketMQListener<Message> {

    private final MessageService messageService;

    @Override
    public void onMessage(Message message) {
        log.info("Received message: {}", message);
        messageService.saveMessage(message);
    }
}
