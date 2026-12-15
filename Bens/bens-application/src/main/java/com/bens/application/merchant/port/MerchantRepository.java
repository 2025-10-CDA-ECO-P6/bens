package com.bens.application.merchant.port;

import com.bens.domain.merchant.Merchant;

public interface MerchantRepository {

    boolean existsByName(String name);

    Merchant save(Merchant merchant);
}