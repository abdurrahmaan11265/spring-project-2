package com.personal.shopbackend.dto;

import lombok.Data;

@Data
public class AddToBagRequest {
    private String userId;
    private String itemId;
    private Integer quantity;
}
