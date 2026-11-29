package com.practice.message_producer.controller;

import com.practice.message_producer.producer.MessageProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/message")
public class SimpleMessageController {

    private final MessageProducer messageProducer;

    public SimpleMessageController(MessageProducer messageProducer) {
        this.messageProducer = messageProducer;
    }

    @PostMapping("/simple-msg")
    public void sendMessage(@RequestBody String msg){
        messageProducer.sendMessage(msg);
    }

}