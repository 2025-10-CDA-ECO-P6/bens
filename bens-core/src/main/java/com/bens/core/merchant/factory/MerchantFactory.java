package com.bens.core.merchant.factory;


import com.bens.core.common.factory.EntityFactory;
import com.bens.core.merchant.command.MerchantCreateCommand;
import com.bens.core.merchant.entity.Merchant;
import org.springframework.stereotype.Component;

@Component
public final class MerchantFactory implements EntityFactory<Merchant, MerchantCreateCommand> {


    @Override
    public Merchant create(MerchantCreateCommand cmd) {
        return Merchant.create(cmd.name(), cmd.apiKeyHash(), cmd.webhookSecretHash());
    }
}
