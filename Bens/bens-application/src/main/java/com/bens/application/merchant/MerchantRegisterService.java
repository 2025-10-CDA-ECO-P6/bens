package com.bens.application.merchant;

import com.bens.application.merchant.command.CollaboratorCreateCommand;
import com.bens.application.merchant.command.MerchantCreateCommand;
import com.bens.application.merchant.command.RegisterMerchantCommand;
import com.bens.application.merchant.factory.CollaboratorFactory;
import com.bens.application.merchant.factory.MerchantFactory;
import com.bens.application.merchant.port.CollaboratorRepository;
import com.bens.application.merchant.port.MerchantRepository;
import com.bens.domain.merchant.Collaborator;
import com.bens.domain.merchant.CollaboratorRole;
import com.bens.domain.merchant.Merchant;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MerchantRegisterService {

    private final MerchantRepository merchantRepository;
    private final CollaboratorRepository collaboratorRepository;
    private final MerchantFactory merchantFactory;
    private final CollaboratorFactory collaboratorFactory;
    private final PasswordEncoder passwordEncoder;

    public MerchantRegisterService(
            MerchantRepository merchantRepository,
            CollaboratorRepository collaboratorRepository,
            MerchantFactory merchantFactory,
            CollaboratorFactory collaboratorFactory,
            PasswordEncoder passwordEncoder) {
        this.merchantRepository = merchantRepository;
        this.collaboratorRepository = collaboratorRepository;
        this.merchantFactory = merchantFactory;
        this.collaboratorFactory = collaboratorFactory;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterMerchantResult registerMerchant(RegisterMerchantCommand command) {
        if (command.name() == null || command.name().isBlank()
                || command.email() == null || command.email().isBlank()
                || command.password() == null || command.password().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name, email and password are required");
        }

        if (merchantRepository.existsByName(command.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Merchant name already used");
        }

        if (collaboratorRepository.existsByEmail(command.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Collaborator email already used");
        }

        Merchant merchant = merchantFactory.create(new MerchantCreateCommand(command.name()));

        Collaborator collaborator = collaboratorFactory.create(new CollaboratorCreateCommand(
                merchant,
                command.email(),
                passwordEncoder.encode(command.password()),
                CollaboratorRole.ADMIN));

        merchant.addCollaborator(collaborator);
        Merchant saved = merchantRepository.save(merchant);
        return new RegisterMerchantResult(saved.getId(), saved.getName());
    }
}