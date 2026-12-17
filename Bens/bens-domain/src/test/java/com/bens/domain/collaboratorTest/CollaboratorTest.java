package com.bens.domain.collaboratorTest;

import com.bens.domain.merchant.Collaborator;
import com.bens.domain.merchant.CollaboratorRole;
import com.bens.domain.merchant.Merchant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("Collaborator")
public class CollaboratorTest {

    private Collaborator collaborator;
    private Merchant merchant;

    @BeforeEach
    void createMerchant() {
        merchant = Merchant.create("A");
    }
    @BeforeEach
    void createCollaborator() {
        collaborator = Collaborator.create(
                merchant,
                "collab@test.fr",
                "$2a$10$dummyBcryptHashForTests",
                CollaboratorRole.ADMIN
        );
    }

    @Test
    @DisplayName("getRole return the right role")
    void getRole_returnsRightRole() {
        assertThat(collaborator.getRole()).isEqualTo(CollaboratorRole.ADMIN);
    }

    @Test
    @DisplayName("create init a new instance for each call")
    void create_returnsNewInstanceEachTime() {
        Merchant merchantB = Merchant.create("B");
        Collaborator collaboratorB = Collaborator.create(
                merchantB,
                "collab@test.fr",
                "$2a$10$dummyBcryptHashForTests",
                CollaboratorRole.ADMIN
        );

        assertThat(collaborator).isNotSameAs(collaboratorB);
    }


}
