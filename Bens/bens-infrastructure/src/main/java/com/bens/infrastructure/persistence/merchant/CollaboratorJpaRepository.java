package com.bens.infrastructure.persistence.merchant;

import com.bens.domain.merchant.Collaborator;
import com.bens.infrastructure.persistence.common.BaseJpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
interface CollaboratorJpaRepository extends BaseJpaRepository<Collaborator> {

    Optional<Collaborator> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Collaborator> findByMerchantId(UUID merchantId);
}