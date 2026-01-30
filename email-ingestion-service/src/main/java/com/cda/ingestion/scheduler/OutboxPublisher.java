package com.cda.ingestion.scheduler;

import com.cda.ingestion.entity.OutboxEventEntity;
import com.cda.ingestion.repository.OutboxEventRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class OutboxPublisher {

    private final KafkaTemplate<String, String> kafka;
    private final OutboxEventRepository repo;

    public OutboxPublisher(KafkaTemplate<String, String> kafka, OutboxEventRepository repo) {
        this.kafka = kafka;
        this.repo = repo;
    }

    @Scheduled(fixedDelay = 3000)
    @Transactional
    public void publish() {

        List<OutboxEventEntity> events = repo.findByStatus("NEW");

        for (OutboxEventEntity e : events) {
            kafka.send("email-request", e.getPayload());
            e.setStatus("SENT");
        }
    }
}

