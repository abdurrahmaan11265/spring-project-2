package com.personal.shopbackend.dto;

public class PaymentWebhookRequest {
    private String event;
    private Payload payload;

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public Payload getPayload() {
        return payload;
    }

    public void setPayload(Payload payload) {
        this.payload = payload;
    }

    public static class Payload {
        private PaymentDetails payment;

        public PaymentDetails getPayment() {
            return payment;
        }

        public void setPayment(PaymentDetails payment) {
            this.payment = payment;
        }
    }

    public static class PaymentDetails {
        private String id;
        private String purchase_id;
        private String status;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getPurchase_id() {
            return purchase_id;
        }

        public void setPurchase_id(String purchase_id) {
            this.purchase_id = purchase_id;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }
    }
}
