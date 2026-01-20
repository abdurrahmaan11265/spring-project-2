package com.personal.shopbackend.service;

import com.personal.shopbackend.dto.AddToBagRequest;
import com.personal.shopbackend.dto.BagItemResponse;
import com.personal.shopbackend.model.BagItem;
import com.personal.shopbackend.model.Item;
import com.personal.shopbackend.repository.BagRepository;
import com.personal.shopbackend.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BagService {
    private final BagRepository bagRepository;
    private final ItemRepository itemRepository;

    public BagItem addToBag(AddToBagRequest request) {

        itemRepository.findById(request.getItemId())
                .orElseThrow(() -> new RuntimeException("Item not found"));

        return bagRepository.findByUserIdAndItemId(request.getUserId(), request.getItemId())
                .map(existingItem -> {
                    existingItem.setQuantity(existingItem.getQuantity() + request.getQuantity());
                    return bagRepository.save(existingItem);
                })
                .orElseGet(() -> {
                    BagItem newItem = new BagItem();
                    newItem.setUserId(request.getUserId());
                    newItem.setItemId(request.getItemId());
                    newItem.setQuantity(request.getQuantity());
                    return bagRepository.save(newItem);
                });
    }

    public List<BagItemResponse> getBag(String userId) {
        return bagRepository.findByUserId(userId).stream()
                .map(item -> {
                    Item foundItem = itemRepository.findById(item.getItemId()).orElse(null);
                    return BagItemResponse.builder()
                            .id(item.getId())
                            .itemId(item.getItemId())
                            .quantity(item.getQuantity())
                            .item(foundItem)
                            .build();
                })
                .collect(Collectors.toList());
    }

    public void clearBag(String userId) {
        bagRepository.deleteByUserId(userId);
    }
}
