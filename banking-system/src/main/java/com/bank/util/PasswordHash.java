package com.bank.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class PasswordHash {

    // will turn a password into a hash
    public static String hash(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(password.getBytes(StandardCharsets.UTF_8));

            StringBuilder text = new StringBuilder();
            for (byte b : bytes) {
                text.append(String.format("%02x", b));   // each byte as two hex characters
            }
            return text.toString();
        } catch (Exception e) {
            throw new RuntimeException("Hashing failed: " + e.getMessage());
        }
    }
}