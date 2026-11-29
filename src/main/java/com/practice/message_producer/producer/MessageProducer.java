package com.practice.message_producer.producer;

import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MessageProducer {

    private static final String simpleMessageTopic = "demo-messages";

    private final KafkaTemplate<String, String> kafkaTemplate;

    MessageProducer(KafkaTemplate<String,String> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String message){
        kafkaTemplate.send(simpleMessageTopic,message);
        log.info("Message Sent : {}",message);
    }
}


