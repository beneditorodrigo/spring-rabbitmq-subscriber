package com.rmq.subscriber.service;

import com.rmq.subscriber.model.QueueMessage;
import jakarta.annotation.PostConstruct;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.boot.json.JsonParseException;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;

@Service
public class SubscriberService {

    ObjectMapper objectMapper;

    @RabbitListener(containerFactory = "listenerContainerFactory", queues = "${rabbitmq.queuename}")
    public void receiveMessage(Message message){
        String jsonMessage = rmqMessageToString(message);
        QueueMessage msgObject = (QueueMessage) jsonToObject(jsonMessage, QueueMessage.class);
        System.out.println(msgObject);
    }

    private String rmqMessageToString(Message message){
        return new String(message.getBody(), StandardCharsets.UTF_8);
    }

    private Object jsonToObject(String jsonString, Class<?> clazz){
        try {
            return objectMapper.readValue(jsonString, clazz);
        } catch (JsonParseException e){
            throw new RuntimeException(e);
        }
    }

    @PostConstruct
    public void init(){
        objectMapper = new ObjectMapper();
    }
}
