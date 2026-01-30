package com.cda.response.service;

import org.springframework.stereotype.Service;

@Service
public class EmailSenderService {

    public void send(String to, byte[] report) {
        System.out.println("Email sent with report");
    }
}

