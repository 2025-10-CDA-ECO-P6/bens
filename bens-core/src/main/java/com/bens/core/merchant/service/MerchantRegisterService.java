package com.bens.core.merchant.service;

import com.bens.core.common.service.TokenGenerator;
import com.bens.core.merchant.command.CollaboratorCreateCommand;
import com.bens.core.merchant.command.MerchantCreateCommand;
import com.bens.core.merchant.dto.RegisterMerchantRequest;
import com.bens.core.merchant.dto.RegisterMerchantResponse;
import com.bens.core.merchant.entity.Collaborator;
import com.bens.core.merchant.entity.CollaboratorRole;
import com.bens.core.merchant.entity.Merchant;
import com.bens.core.merchant.factory.CollaboratorFactory;
import com.bens.core.merchant.factory.MerchantFactory;
import com.bens.core.merchant.repository.CollaboratorRepository;
import com.bens.core.merchant.repository.MerchantRepository;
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


    public MerchantRegisterService(MerchantRepository merchantRepository, CollaboratorRepository collaboratorRepository, MerchantFactory merchantFactory, CollaboratorFactory collaboratorFactory, PasswordEncoder passwordEncoder) {
        this.merchantRepository = merchantRepository;
        this.collaboratorRepository = collaboratorRepository;
        this.merchantFactory = merchantFactory;
        this.collaboratorFactory = collaboratorFactory;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterMerchantResponse registerMerchant(RegisterMerchantRequest request) {

        if (request.name() == null || request.name().isBlank()
                || request.email() == null || request.email().isBlank()
                || request.password() == null || request.password().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name, email and password are required");
        }

        if (merchantRepository.existsByName(request.name())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Merchant name already used"
            );
        }

        if (collaboratorRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Collaborator email already used"
            );
        }

        String apiKey = TokenGenerator.generate();
        String webhookSecret = TokenGenerator.generate();

        Merchant merchant = merchantFactory.create(new MerchantCreateCommand(
                request.name(),
                passwordEncoder.encode(apiKey),
                passwordEncoder.encode(webhookSecret)
        ));

        // on derive le collaborateur de l'utilisateur qui inscrit le code marchant , on cree le collaborateurs avec ces infos et ensuiite on viens l'ajouter a la liste des collaborateur de l'objet Merchant en mémoire -> comme grace a CASCADE.ALL dsans l'entity on persiste en appelant save() uniquement sur le repository de Merchant
        Collaborator collaborator = collaboratorFactory.create(new CollaboratorCreateCommand(
                merchant,
                request.email(),
                passwordEncoder.encode(request.password()),
                CollaboratorRole.ADMIN
        ));

        merchant.addCollaborator(collaborator);
        Merchant saved = merchantRepository.save(merchant);
        return new RegisterMerchantResponse(saved.getId(), request.name(), apiKey, webhookSecret);
    }


}
