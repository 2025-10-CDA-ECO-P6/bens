package com.bens.application.merchant.port;

public interface CollaboratorRepository {

    boolean existsByEmail(String email);
}