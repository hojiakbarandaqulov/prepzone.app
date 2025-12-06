package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.ApiResponse;
import org.example.dto.transaction.ClickTransactionRequest;
import org.example.enums.TransactionStatus;
import org.example.model.ClickTransaction;
import org.example.repository.ClickTransactionRepository;
import org.example.service.ClickPaymentService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.Map;


@RequiredArgsConstructor
@Service
@Slf4j
public class ClickPaymentServiceImpl implements ClickPaymentService {

    @Value("${click.api_url}")
    private String apiUrl;

    @Value("${click.service_id}")
    private String serviceId;

    @Value("${click.merchant_id}")
    private String merchantId;

    private final RestTemplate restTemplate=new RestTemplate();
    private final ClickTransactionRepository repository;

    @Override
    public ApiResponse<Map<String, Object>> createTransaction(ClickTransactionRequest request) {

        if (!isValidCard(request.getCardNumber())) {
            throw new IllegalArgumentException("Invalid card number");
        }
        String cardType =cardType(request.getCardNumber());
        String maskedCard = "**** **** **** " + request.getCardNumber().substring(12);
        Long trxId=System.currentTimeMillis();
        String url=apiUrl+"/merchant/payments/create";
        Map<String,Object> body=Map.of(
                "service_id",serviceId,
                "merchant_id",merchantId,
                "amount",request.getAmount(),
                "transaction_param",trxId
        );
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        Map<String, Object> clickResponse = restTemplate
                .postForObject(url, entity, Map.class);

        // 6) Transaction save
        ClickTransaction trx = new ClickTransaction();
        trx.setAmount(request.getAmount());
        trx.setCardMasked(maskedCard);
        trx.setCardType(cardType);
        trx.setTransactionId(trxId);
        trx.setStatus(TransactionStatus.CREATED);
        trx.setCreatedDate(LocalDateTime.now());
        repository.save(trx);

        return ApiResponse.ok(clickResponse);
    }

    private static boolean isValidCard(String card) {
        if (card == null || !card.matches("\\d{16}")) {
            return false;
        }
        int sum = 0;
        boolean alternate = false;

        for (int i = card.length() - 1; i >= 0; i--) {
            int n = Integer.parseInt(card.substring(i, i + 1));
            if (alternate) {
                n *= 2;
                if (n > 9) {
                    n = (n % 10) + 1;
                }
            }
            sum += n;
            alternate = !alternate;
        }

        return (sum % 10 == 0);
    }

    // UzCard + Humo aniqlash
    private static String cardType(String card) {
        if (card.startsWith("8600"))
            return "UZCARD";
        if (card.startsWith("9860"))
            return "HUMO";
        return "UNKNOWN";
    }
}
