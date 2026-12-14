package com.bens.core.merchant.controller;

import com.bens.core.merchant.dto.RegisterMerchantRequest;
import com.bens.core.merchant.dto.RegisterMerchantResponse;
import com.bens.core.merchant.service.MerchantRegisterService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/merchants")
public class MerchantRegisterController {

    private final MerchantRegisterService merchantRegisterService;

    public MerchantRegisterController(MerchantRegisterService merchantRegisterService) {
        this.merchantRegisterService = merchantRegisterService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterMerchantResponse register(@RequestBody RegisterMerchantRequest request) {
        return merchantRegisterService.registerMerchant(request);
    }
}
