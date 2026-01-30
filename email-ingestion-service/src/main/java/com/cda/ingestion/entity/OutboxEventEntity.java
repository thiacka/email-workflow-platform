package com.cda.ingestion.entity;

@Entity
@Table(name = "outbox_event")
public class OutboxEventEntity {

    @Id
    private UUID id;

    private UUID aggregateId;
    private String eventType;
    private String payload;
    private String status;
    private int retryCount;
}
