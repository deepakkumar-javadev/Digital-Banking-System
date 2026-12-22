package org.deepak.banking.util;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;
@Component
public class AccountNumberGenerator {

    private static final String BANK_PREFIX = "5200";
    private final SecureRandom random = new SecureRandom();

    /** 12 digit account number: 4 digit bank prefix + 8 random digits */
    public String generate() {
        long number = (long) (random.nextDouble() * 90_000_000L) + 10_000_000L;
        return BANK_PREFIX + number;
    }
}
