package com.cda.ingestion.service;

@Service
@Transactional
public class EmailIngestionService {

    private final EmailRequestRepository emailRepo;
    private final OutboxEventRepository outboxRepo;

    public void ingest(String sender, String content) {

        String businessHash = DigestUtils.sha256Hex(sender + content);

        EmailRequestEntity email = new EmailRequestEntity();
        email.setId(UUID.randomUUID());
        email.setSender(sender);
        email.setBusinessHash(businessHash);
        email.setReceivedAt(Instant.now());

        emailRepo.save(email);

        OutboxEventEntity event = new OutboxEventEntity();
        event.setId(UUID.randomUUID());
        event.setAggregateId(email.getId());
        event.setEventType("EMAIL_RECEIVED");
        event.setPayload("{\"emailId\":\"" + email.getId() + "\"}");
        event.setStatus("NEW");

        outboxRepo.save(event);
    }
}
