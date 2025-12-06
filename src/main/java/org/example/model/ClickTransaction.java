package org.example.model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;
import org.example.enums.TransactionStatus;
import org.example.model.base.BaseEntity;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class ClickTransaction extends BaseEntity {

    private String cardMasked;

    private String cardType;

    private Long amount;

    private Long transactionId;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

}
