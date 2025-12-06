package org.example.controller;

import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.dto.ApiResponse;
import org.example.dto.transaction.ClickTransactionRequest;
import org.example.service.ClickPaymentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/click")
@RequiredArgsConstructor
public class ClickController {

    private final ClickPaymentService clickPaymentService;

    @PermitAll
    @PostMapping("transaction/create")
    public ApiResponse<?> createTransaction(@RequestBody @Valid ClickTransactionRequest request) {
       return ApiResponse.ok(clickPaymentService.createTransaction(request));
    }
}
