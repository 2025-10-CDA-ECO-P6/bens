package com.bens.application.merchant.command;

public record RegisterMerchantCommand(
        String name,
        String email,
        String password
) {}