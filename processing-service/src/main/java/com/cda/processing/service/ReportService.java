package com.cda.processing.service;

import org.springframework.stereotype.Service;

@Service
public class ReportService {

    public byte[] generateReport(String emailId) {
        return ("Report for " + emailId).getBytes();
    }
}

