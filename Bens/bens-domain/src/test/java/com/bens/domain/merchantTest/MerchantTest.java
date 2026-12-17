package com.bens.domain.merchantTest;

import com.bens.domain.merchant.Collaborator;
import com.bens.domain.merchant.CollaboratorRole;
import com.bens.domain.merchant.Merchant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

@DisplayName("Merchant")
class MerchantTest {
    private Merchant merchant;

    @BeforeEach
    void createMerchant() {
        merchant = Merchant.create("A");
    }

    @Test
    @DisplayName("create init the name")
    void create_setsName() {
        assertThat(merchant.getName()).isEqualTo("A");
    }

    @Test
    @DisplayName("create init a new instance for each call")
    void create_returnsNewInstanceEachTime() {
        Merchant scd = Merchant.create("B");
        assertThat(merchant).isNotSameAs(scd);
    }

    @Test
    @DisplayName("addCollaborator accept a collaborator linked to this merchant")
    void addCollaborator_doesNotThrowWhenCollaboratorReferencesThisMerchant() {
        Collaborator admin = Collaborator.create(
                merchant,
                "admin@test.fr",
                "$2a$10$dummyBcryptHashForTests",
                CollaboratorRole.ADMIN

        );

        assertThatCode( () -> merchant.addCollaborator(admin))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("addCollaborator add collaborator in Merchant's collaborator's list in memory")
    void addCollaborator_doesAddCollaboratorInMerchantsCollabsList() {
        Collaborator admin = Collaborator.create(
                merchant,
                "admin@test.fr",
                "$2a$10$dummyBcryptHashForTests",
                CollaboratorRole.ADMIN

        );
        merchant.addCollaborator(admin);
        assertThat(merchant.collaboratorCount()).isEqualTo(1);

    }
}