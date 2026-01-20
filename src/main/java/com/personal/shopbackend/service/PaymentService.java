package com.personal.shopbackend.service;

import com.personal.shopbackend.dto.PaymentRequest;
import com.personal.shopbackend.dto.PaymentWebhookRequest;
import com.personal.shopbackend.model.Purchase;
import com.personal.shopbackend.model.Payment;
import com.personal.shopbackend.repository.PurchaseRepository;
import com.personal.shopbackend.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final PurchaseRepository purchaseRepository;

    public Payment createPayment(PaymentRequest request) {
        Purchase purchase = purchaseRepository.findById(request.getPurchaseId())
                .orElseThrow(() -> new RuntimeException("Purchase not found"));

        if (!"CREATED".equals(purchase.getStatus())) {
            throw new RuntimeException("Purchase already paid or cancelled");
        }

        Payment payment = new Payment();
        payment.setPurchaseId(request.getPurchaseId());
        payment.setAmount(request.getAmount());
        payment.setStatus("PENDING");
        payment.setPaymentId("pay_mock_" + UUID.randomUUID().toString().substring(0, 8));

        Payment savedPayment = paymentRepository.save(payment);

        simulatePaymentSuccess(savedPayment.getPaymentId(), request.getPurchaseId());

        return savedPayment;
    }

    @Async
    public void simulatePaymentSuccess(String paymentId, String purchaseId) {
        try {
            Thread.sleep(3000);
            System.out.println("Simulating Webhook for Payment: " + paymentId);

            processWebhook(paymentId, purchaseId, "captured");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void processWebhook(String paymentId, String purchaseId, String status) {
        if ("captured".equals(status)) {
            Payment payment = paymentRepository.findByPurchaseId(purchaseId)
                    .orElseThrow(() -> new RuntimeException("Payment not found for Purchase"));

            payment.setStatus("SUCCESS");
            paymentRepository.save(payment);

            Purchase purchase = purchaseRepository.findById(purchaseId)
                    .orElseThrow(() -> new RuntimeException("Purchase not found"));
            purchase.setStatus("PAID");
            purchaseRepository.save(purchase);

            System.out.println("Purchase " + purchaseId + " updated to PAID");
        }
    }
}
