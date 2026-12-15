package com.bens.dashboard.web.auth;

public record RegisterMerchantRequest(
        String name,
        String email,
        String password
) {}