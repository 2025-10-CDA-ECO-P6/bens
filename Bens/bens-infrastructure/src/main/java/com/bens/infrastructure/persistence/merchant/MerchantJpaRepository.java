package com.bens.infrastructure.persistence.merchant;

import com.bens.domain.merchant.Merchant;
import com.bens.infrastructure.persistence.common.BaseJpaRepository;
import org.springframework.stereotype.Repository;

@Repository
interface MerchantJpaRepository extends BaseJpaRepository<Merchant> {

    boolean existsByName(String name);
}