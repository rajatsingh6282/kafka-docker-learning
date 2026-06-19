package com.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class MessageConsumer {

    @KafkaListener(
        topics = "test-topic",
        groupId = "group1"
    )
    public void consume(String msg) {

        System.out.println(
            "Received Message = " + msg
        );
    }
}