package com.bens.core.merchant.entity;

import com.bens.core.common.entity.BaseEntity;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "merchants")
@Access(AccessType.FIELD)
public class Merchant extends BaseEntity {


    @Column(nullable = false)
    private String name;

    @Column(name = "api_key_hash", nullable = false, unique = true)
    private String apiKeyHash;

    @Column(name = "webhook_secret_hash", nullable = false)
    private String webhookSecretHash;

    @OneToMany(mappedBy = "merchant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Collaborator> collaborators = new ArrayList<>();

    
    protected  Merchant() {};

    public static Merchant create(String name, String apiKeyHash, String webhookSecretHash) {
            Merchant m = new Merchant();
            m.name = name;
            m.apiKeyHash = apiKeyHash;
            m.webhookSecretHash = webhookSecretHash;
            return m;
    }

    public void addCollaborator(Collaborator collaborator) {
        collaborators.add(collaborator);
    }



    

   
}
