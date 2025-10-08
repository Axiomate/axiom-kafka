package com.axiom.kafka.consumer;

import com.axiom.kafka.dto.KafkaPayload;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(topics = "${app.topic}", groupId = "axiom-group")
    public void consume(KafkaPayload payload) {
        System.out.println("📨 Received message: " + payload.getMessage());
    }
}
