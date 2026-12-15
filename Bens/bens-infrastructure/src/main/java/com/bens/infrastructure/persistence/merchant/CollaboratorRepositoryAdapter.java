package com.bens.infrastructure.persistence.merchant;

import com.bens.application.merchant.port.CollaboratorRepository;
import org.springframework.stereotype.Repository;

@Repository
public class CollaboratorRepositoryAdapter implements CollaboratorRepository {

    private final CollaboratorJpaRepository jpaRepository;

    public CollaboratorRepositoryAdapter(CollaboratorJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }
}