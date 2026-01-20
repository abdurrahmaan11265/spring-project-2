package com.personal.shopbackend.controller;

import com.personal.shopbackend.dto.AddToBagRequest;
import com.personal.shopbackend.dto.BagItemResponse;
import com.personal.shopbackend.model.BagItem;
import com.personal.shopbackend.service.BagService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bags")
@RequiredArgsConstructor
public class BagController {
    private final BagService bagService;

    @PostMapping("/add")
    public BagItem addToBag(@RequestBody AddToBagRequest request) {
        return bagService.addToBag(request);
    }

    @GetMapping("/{userId}")
    public List<BagItemResponse> getBag(@PathVariable String userId) {
        return bagService.getBag(userId);
    }

    @DeleteMapping("/{userId}/clear")
    public Map<String, String> clearBag(@PathVariable String userId) {
        bagService.clearBag(userId);
        return Map.of("message", "Bag cleared successfully");
    }
}
