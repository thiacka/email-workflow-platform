package com.cda.workflow.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class EmailKafkaConsumer {

    private final RuntimeService runtimeService;

    @KafkaListener(topics = "email-request")
    public void consume(String payload) {

        String emailId = extract(payload);

        runtimeService.startProcessInstanceByKey(
                "email_request_process",
                Map.of("emailId", emailId)
        );
    }
}

