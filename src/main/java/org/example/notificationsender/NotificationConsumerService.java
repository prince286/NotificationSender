package org.example.notificationsender;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumerService {

    @KafkaListener(topics = "SMS",groupId = "group-1")
    public void consumeSMS(String message){
        System.out.println("SMS : " + message);
    }

    @KafkaListener(topics = "EMAIL",groupId = "group-1")
    public void consumeEmail(String message){
        System.out.println("EMAIL :" + message);
    }
}
