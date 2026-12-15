package com.bens.infrastructure.persistence.merchant;

import com.bens.application.merchant.port.MerchantRepository;
import com.bens.domain.merchant.Merchant;
import org.springframework.stereotype.Repository;

@Repository
public class MerchantRepositoryAdapter implements MerchantRepository {

    private final MerchantJpaRepository jpaRepository;

    public MerchantRepositoryAdapter(MerchantJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existsByName(String name) {
        return jpaRepository.existsByName(name);
    }

    @Override
    public Merchant save(Merchant merchant) {
        return jpaRepository.save(merchant);
    }
}