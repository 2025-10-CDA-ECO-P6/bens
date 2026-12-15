package com.bens.application.merchant.factory;

import com.bens.application.common.EntityFactory;
import com.bens.application.merchant.command.MerchantCreateCommand;
import com.bens.domain.merchant.Merchant;
import org.springframework.stereotype.Component;

@Component
public final class MerchantFactory implements EntityFactory<Merchant, MerchantCreateCommand> {

    @Override
    public Merchant create(MerchantCreateCommand cmd) {
        return Merchant.create(cmd.name());
    }
}