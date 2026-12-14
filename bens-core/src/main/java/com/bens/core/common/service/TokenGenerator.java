package com.bens.core.common.service;

import java.security.SecureRandom;
import java.util.Base64;

public final class TokenGenerator {

    private TokenGenerator() {}

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final int DEFAULT_BYTES = 32;

    public static String generate() {
        byte[] bytes = new byte[DEFAULT_BYTES];
        RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}