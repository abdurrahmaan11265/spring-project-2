package com.personal.shopbackend.service;

import com.personal.shopbackend.dto.PurchaseResponse;
import com.personal.shopbackend.model.*;
import com.personal.shopbackend.repository.BagRepository;
import com.personal.shopbackend.repository.PurchaseItemRepository;
import com.personal.shopbackend.repository.PurchaseRepository;
import com.personal.shopbackend.repository.PaymentRepository;
import com.personal.shopbackend.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseService {
    private final PurchaseRepository purchaseRepository;
    private final PurchaseItemRepository purchaseItemRepository;
    private final BagRepository bagRepository;
    private final ItemRepository itemRepository;
    private final PaymentRepository paymentRepository;

    @Transactional
    public PurchaseResponse createPurchase(String userId) {

        List<BagItem> bagItems = bagRepository.findByUserId(userId);
        if (bagItems.isEmpty()) {
            throw new RuntimeException("Bag is empty");
        }

        double totalAmount = 0.0;
        List<PurchaseItem> purchaseItems = new ArrayList<>();

        Purchase purchase = new Purchase();
        purchase.setUserId(userId);
        purchase.setStatus("CREATED");
        purchase.setCreatedAt(Instant.now());

        final Purchase savedPurchase = purchaseRepository.save(purchase);

        for (BagItem bagItem : bagItems) {
            Item item = itemRepository.findById(bagItem.getItemId())
                    .orElseThrow(() -> new RuntimeException("Item not found"));

            Integer stock = item.getStock() != null ? item.getStock() : 0;
            if (stock < bagItem.getQuantity()) {
                throw new RuntimeException("Insufficient stock for Item: " + item.getName());
            }

            item.setStock(stock - bagItem.getQuantity());
            itemRepository.save(item);

            PurchaseItem purchaseItem = new PurchaseItem();
            purchaseItem.setPurchaseId(savedPurchase.getId());
            purchaseItem.setItemId(bagItem.getItemId());
            purchaseItem.setQuantity(bagItem.getQuantity());
            purchaseItem.setPrice(item.getPrice());

            purchaseItems.add(purchaseItemRepository.save(purchaseItem));

            double price = item.getPrice() != null ? item.getPrice() : 0.0;
            totalAmount += price * bagItem.getQuantity();
        }

        savedPurchase.setTotalAmount(totalAmount);
        purchaseRepository.save(savedPurchase);

        bagRepository.deleteByUserId(userId);

        return PurchaseResponse.builder()
                .id(savedPurchase.getId())
                .userId(savedPurchase.getUserId())
                .totalAmount(savedPurchase.getTotalAmount())
                .status(savedPurchase.getStatus())
                .createdAt(savedPurchase.getCreatedAt())
                .items(purchaseItems)
                .build();
    }

    public PurchaseResponse getPurchase(String purchaseId) {
        Purchase purchase = purchaseRepository.findById(purchaseId)
                .orElseThrow(() -> new RuntimeException("Purchase not found"));

        List<PurchaseItem> items = purchaseItemRepository.findByPurchaseId(purchaseId);
        Payment payment = paymentRepository.findByPurchaseId(purchaseId).orElse(null);

        return PurchaseResponse.builder()
                .id(purchase.getId())
                .userId(purchase.getUserId())
                .totalAmount(purchase.getTotalAmount())
                .status(purchase.getStatus())
                .createdAt(purchase.getCreatedAt())
                .items(items)
                .payment(payment)
                .build();
    }
}
