package com.cda.ingestion.entity;

@Entity
@Table(name = "email_request",
        uniqueConstraints = @UniqueConstraint(columnNames = "businessHash"))
public class EmailRequestEntity {

    @Id
    @GeneratedValue
    private UUID id;

    private String sender;
    private String businessHash;
    private Instant receivedAt;
}

