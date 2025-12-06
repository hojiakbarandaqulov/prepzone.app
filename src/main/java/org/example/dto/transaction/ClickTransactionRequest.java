package org.example.dto.transaction;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClickTransactionRequest {
    @NotBlank(message = "cardNumber required")
    private String cardNumber;
    @NotNull(message = "amount required")
    private Long amount;
}
