package com.bens.domain.merchant;

import com.bens.domain.common.BaseEntity;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "collaborators")
@Access(AccessType.FIELD)
public class Collaborator extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "merchant_id", nullable = false)
    private Merchant merchant;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private CollaboratorRole role;

    @Column(name = "is_active", nullable = false)
    private boolean active = true;

    protected Collaborator() {}

    public CollaboratorRole getRole() {
        return role;
    }

    public static Collaborator create(Merchant merchant, String email, String passwordHash, CollaboratorRole role) {
        Collaborator c = new Collaborator();
        c.merchant = merchant;
        c.email = email;
        c.passwordHash = passwordHash;
        c.role = role;
        return c;
    }
}