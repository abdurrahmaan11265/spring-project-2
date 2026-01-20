package com.personal.shopbackend.controller;

import com.personal.shopbackend.dto.CreatePurchaseRequest;
import com.personal.shopbackend.dto.PurchaseResponse;
import com.personal.shopbackend.service.PurchaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/purchases")
@RequiredArgsConstructor
public class PurchaseController {
    private final PurchaseService purchaseService;

    @PostMapping
    public PurchaseResponse createPurchase(@RequestBody CreatePurchaseRequest request) {
        return purchaseService.createPurchase(request.getUserId());
    }

    @GetMapping("/{purchaseId}")
    public PurchaseResponse getPurchase(@PathVariable String purchaseId) {
        return purchaseService.getPurchase(purchaseId);
    }
}
