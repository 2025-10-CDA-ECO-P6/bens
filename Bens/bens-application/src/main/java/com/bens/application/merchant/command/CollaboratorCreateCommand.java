package com.bens.application.merchant.command;

import com.bens.domain.merchant.CollaboratorRole;
import com.bens.domain.merchant.Merchant;

public record CollaboratorCreateCommand(
        Merchant merchant,
        String email,
        String passwordHash,
        CollaboratorRole role
) {}