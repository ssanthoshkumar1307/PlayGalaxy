package com.playgalaxy.commerce.dtos;

public class PaymentResponse {

    private String paymentId;
    private String orderId;
    private int amount;
    private String currency;
    private String keyId;

    public PaymentResponse(String paymentId, String orderId,
                           int amount, String currency,
                           String keyId) {

        this.paymentId = paymentId;
        this.orderId = orderId;
        this.amount = amount;
        this.currency = currency;
        this.keyId = keyId;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public String getOrderId() {
        return orderId;
    }

    public int getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getKeyId() {
        return keyId;
    }
}
