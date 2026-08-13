package edu.anant.util;



import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class AccountNumberGenerator {

    private static final SecureRandom RANDOM = new SecureRandom();

    public String generate() {

        StringBuilder builder = new StringBuilder();

        builder.append(10 + RANDOM.nextInt(90));

        for (int i = 0; i < 10; i++) {
            builder.append(RANDOM.nextInt(10));
        }

        return builder.toString();
    }

}