package com.bens.core.merchant.command;

import com.bens.core.merchant.entity.CollaboratorRole;
import com.bens.core.merchant.entity.Merchant;


public record CollaboratorCreateCommand(
        Merchant merchant,
        String email,
        String passwordHash,
        CollaboratorRole role
) {}
