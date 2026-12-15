package com.bens.application.merchant.factory;

import com.bens.application.common.EntityFactory;
import com.bens.application.merchant.command.CollaboratorCreateCommand;
import com.bens.domain.merchant.Collaborator;
import org.springframework.stereotype.Component;

@Component
public final class CollaboratorFactory implements EntityFactory<Collaborator, CollaboratorCreateCommand> {

    @Override
    public Collaborator create(CollaboratorCreateCommand cmd) {
        return Collaborator.create(cmd.merchant(), cmd.email(), cmd.passwordHash(), cmd.role());
    }
}