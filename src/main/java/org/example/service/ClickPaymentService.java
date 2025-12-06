package org.example.service;

import org.example.dto.ApiResponse;
import org.example.dto.transaction.ClickTransactionRequest;

public interface ClickPaymentService {


    ApiResponse<?> createTransaction(ClickTransactionRequest request);

}
