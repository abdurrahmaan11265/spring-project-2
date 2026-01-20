package com.personal.shopbackend.dto;

import com.personal.shopbackend.model.Item;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BagItemResponse {
    private String id;
    private String itemId;
    private Integer quantity;
    private Item item;
}
