package com.fraud.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import com.fraud.dto.TransactionRequestDto;

public final class IdempotencyUtil {

    private IdempotencyUtil() {
    }

    public static String generateKey(TransactionRequestDto dto) {

        String raw = dto.getCustomerId()
                + "-"
                + dto.getMerchantId()
                + "-"
                + dto.getAmount()
                + "-"
                + dto.getCurrency()
                + "-"
                + dto.getTransactionType();

        try {

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] hash =
                    digest.digest(raw.getBytes(StandardCharsets.UTF_8));

            StringBuilder builder = new StringBuilder();

            for (byte b : hash) {

                builder.append(String.format("%02x", b));

            }

            return builder.toString();

        } catch (NoSuchAlgorithmException ex) {

            throw new RuntimeException(ex);

        }

    }

}