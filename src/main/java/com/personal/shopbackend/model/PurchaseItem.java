package com.personal.shopbackend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "purchase_items")
public class PurchaseItem {
    @Id
    private String id;
    private String purchaseId;
    private String itemId;
    private Integer quantity;
    private Double price;
}
