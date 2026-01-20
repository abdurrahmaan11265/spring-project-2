package com.personal.shopbackend.dto;

import com.personal.shopbackend.model.PurchaseItem;
import com.personal.shopbackend.model.Payment;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class PurchaseResponse {
    private String id;
    private String userId;
    private Double totalAmount;
    private String status;
    private Instant createdAt;
    private List<PurchaseItem> items;
    private Payment payment;
}
