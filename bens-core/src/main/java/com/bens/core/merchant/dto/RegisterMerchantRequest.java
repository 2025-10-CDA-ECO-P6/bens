package com.bens.core.merchant.dto;

import java.util.UUID;

public record RegisterMerchantRequest(
        String name,
        String email,
        String password
) {}
