package com.axiom.kafka.producer;

import com.axiom.kafka.dto.KafkaPayload;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

    private final KafkaTemplate<String, KafkaPayload> kafkaTemplate;

    @Value("${app.topic}")
    private String topicName;

    public KafkaProducer(KafkaTemplate<String, KafkaPayload> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(KafkaPayload payload) {
        kafkaTemplate.send(topicName, payload);
        System.out.println("✅ Sent message to Kafka: " + payload.getMessage());
    }
}
