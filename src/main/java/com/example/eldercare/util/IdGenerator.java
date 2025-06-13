package com.example.eldercare.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class IdGenerator {
    private static final DateTimeFormatter BATCH_ID_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    
    public static String generateBatchId() {
        return "BATCH_" + LocalDateTime.now().format(BATCH_ID_FORMATTER);
    }
} 