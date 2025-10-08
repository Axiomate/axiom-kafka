package com.axiom.kafka.dto;

import java.time.Instant;

public class KafkaPayload {
    private String id;
    private String type;
    private String message;
    private Instant createdAt = Instant.now();

    public KafkaPayload() {}

    public KafkaPayload(String id, String type, String message) {
        this.id = id;
        this.type = type;
        this.message = message;
        this.createdAt = Instant.now();
    }
    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}

