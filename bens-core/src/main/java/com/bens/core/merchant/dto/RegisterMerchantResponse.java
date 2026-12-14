package com.bens.core.merchant.dto;

import java.util.UUID;

public record RegisterMerchantResponse(
   UUID id,
   String name,
   String apiKey,
   String webhookSecret
) {}
