package com.bens.dashboard.web.auth;

import com.bens.application.merchant.MerchantRegisterService;
import com.bens.application.merchant.RegisterMerchantResult;
import com.bens.application.merchant.command.RegisterMerchantCommand;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard/v1/auth")
public class AuthRegisterController {

    private final MerchantRegisterService merchantRegisterService;

    public AuthRegisterController(MerchantRegisterService merchantRegisterService) {
        this.merchantRegisterService = merchantRegisterService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterMerchantResponse register(@RequestBody RegisterMerchantRequest request) {
        RegisterMerchantResult result = merchantRegisterService.registerMerchant(
                new RegisterMerchantCommand(request.name(), request.email(), request.password()));
        return new RegisterMerchantResponse(result.id(), result.name());
    }
}