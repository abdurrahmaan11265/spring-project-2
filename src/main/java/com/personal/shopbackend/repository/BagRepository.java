package com.personal.shopbackend.repository;

import com.personal.shopbackend.model.BagItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BagRepository extends MongoRepository<BagItem, String> {
    List<BagItem> findByUserId(String userId);

    Optional<BagItem> findByUserIdAndItemId(String userId, String itemId);

    void deleteByUserId(String userId);
}
