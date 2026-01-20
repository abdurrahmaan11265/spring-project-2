package com.personal.shopbackend.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private String purchaseId;
    private Double amount;
}
