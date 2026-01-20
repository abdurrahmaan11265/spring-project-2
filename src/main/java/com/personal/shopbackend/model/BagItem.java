package com.personal.shopbackend.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "bag_items")
public class BagItem {
    @Id
    private String id;
    private String userId;
    private String itemId;
    private Integer quantity;
}
