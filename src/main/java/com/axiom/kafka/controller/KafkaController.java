package com.axiom.kafka.controller;

import com.axiom.kafka.dto.KafkaPayload;
import com.axiom.kafka.producer.KafkaProducer;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/events")
public class KafkaController {

    private final KafkaProducer producer;

    public KafkaController(KafkaProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String sendEvent(@RequestParam String type, @RequestParam String message) {
        KafkaPayload payload = new KafkaPayload(UUID.randomUUID().toString(), type, message);
        producer.sendEvent(payload);
        return "Event sent to Kafka topic!";
    }
}

