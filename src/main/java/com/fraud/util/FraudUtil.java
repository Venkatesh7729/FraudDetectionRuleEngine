package com.fraud.util;

import java.util.UUID;

public final class FraudUtil {

    private FraudUtil() {
    }

    public static String generateTransactionId() {

        return "TXN-" +
                UUID.randomUUID()
                        .toString()
                        .replace("-", "")
                        .substring(0, 16)
                        .toUpperCase();

    }

    public static String generateReasonCode(String rule) {

        return rule.toUpperCase()
                .replace(" ", "_");

    }

}