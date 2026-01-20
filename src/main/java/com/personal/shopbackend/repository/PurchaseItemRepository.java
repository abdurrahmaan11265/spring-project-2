package com.personal.shopbackend.repository;

import com.personal.shopbackend.model.PurchaseItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PurchaseItemRepository extends MongoRepository<PurchaseItem, String> {
    List<PurchaseItem> findByPurchaseId(String purchaseId);
}
