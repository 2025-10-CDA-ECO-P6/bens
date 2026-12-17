package com.bens.domain.merchant;

import com.bens.domain.common.BaseEntity;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

/**
 * Organisator tenant. {@code MERCHANT_API_KEYS}.
 */
@Entity
@Table(name = "merchants")
@Access(AccessType.FIELD)
public class Merchant extends BaseEntity {

    @Column(nullable = false)
    private String name;

    /** Secret  orga — nullable while no creation in dashboard from ADMIN. */
    @Column(name = "webhook_secret_hash")
    private String webhookSecretHash;

    @OneToMany(mappedBy = "merchant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Collaborator> collaborators = new ArrayList<>();

    protected Merchant() {}

    public static Merchant create(String name) {
        Merchant m = new Merchant();
        m.name = name;
        return m;
    }

    public void addCollaborator(Collaborator collaborator) {
        collaborators.add(collaborator);
    }

    public String getName() {
        return name;
    }

    public int collaboratorCount() {
        return collaborators.size();
    }
}