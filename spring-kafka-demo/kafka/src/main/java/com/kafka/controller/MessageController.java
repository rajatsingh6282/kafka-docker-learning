package com.kafka.controller;

import com.kafka.producer.MessageProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class MessageController {

    @Autowired
    private MessageProducer producer;

    @GetMapping("/send")
    public String send(
            @RequestParam String msg
    ) {

        producer.send(msg);

        return "Sent";
    }
}