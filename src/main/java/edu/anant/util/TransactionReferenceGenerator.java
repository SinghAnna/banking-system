package edu.anant.util;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class TransactionReferenceGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

    public String generate() {

        return "TXN"
                + LocalDateTime.now().format(FORMATTER)
                + RANDOM.nextInt(1000, 10000);
    }
}