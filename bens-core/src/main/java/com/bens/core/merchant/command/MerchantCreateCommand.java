package com.bens.core.merchant.command;

public record MerchantCreateCommand(
        String name,
        String apiKeyHash,
        String webhookSecretHash
) {}
