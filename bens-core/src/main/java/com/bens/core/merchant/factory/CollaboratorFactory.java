package com.bens.core.merchant.factory;

import com.bens.core.common.factory.EntityFactory;
import com.bens.core.merchant.command.CollaboratorCreateCommand;
import com.bens.core.merchant.entity.Collaborator;
import org.springframework.stereotype.Component;

@Component
public final class CollaboratorFactory implements EntityFactory<Collaborator, CollaboratorCreateCommand> {

    @Override
    public Collaborator create(CollaboratorCreateCommand cmd) {
        return Collaborator.create(cmd.merchant(), cmd.email(), cmd.passwordHash(), cmd.role());
    }
}
