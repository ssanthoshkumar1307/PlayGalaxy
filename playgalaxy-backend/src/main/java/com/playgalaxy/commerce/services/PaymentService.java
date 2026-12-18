
package com.playgalaxy.commerce.services;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.Map;
import java.util.UUID;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.playgalaxy.commerce.dtos.PaymentResponse;
import com.playgalaxy.commerce.dtos.PaymentVerifyRequest;
import com.playgalaxy.commerce.models.Payment;
import com.playgalaxy.commerce.repos.PaymentRepo;

@Service
public class PaymentService {

    private final PaymentRepo payRepo;
    private final RestClient razorpayClient;

    @Value("${razorpay.key-id}")
    private String keyId;

    @Value("${razorpay.key-secret}")
    private String keySecret;

    public PaymentService(PaymentRepo payRepo, RestClient razorpayClient) {
        this.payRepo = payRepo;
        this.razorpayClient = razorpayClient;
    }
    
    

    // 1. Create Payment
    public PaymentResponse buyGame(String userId, String gameId, double amount) {

        int amountInPaise = (int) Math.round(amount * 100);

        Map<String, Object> data = new HashMap<>();
        data.put("amount", amountInPaise);
        data.put("currency", "INR");
        data.put("receipt", "PG_" + UUID.randomUUID());

        Map<?, ?> order = razorpayClient.post()
                .uri("/orders")
                .body(data)
                .retrieve()
                .body(Map.class);

        String orderId = (String) order.get("id");

        String payId = "PG_" + UUID.randomUUID()
                .toString().substring(0, 8).toUpperCase();

        String time = LocalDateTime.now().toString();

        Payment payment = new Payment(
                payId, userId, gameId, amount,
                "PENDING", time, orderId, null
        );

        payRepo.save(payment);

        return new PaymentResponse(
                payId, orderId, amountInPaise, "INR", keyId
        );
    }

    
    
    // 2. Verify Payment
    public String verifyPayment(PaymentVerifyRequest request) {

        Payment payment = payRepo.findById(request.getPaymentId())
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (!payment.getOrderId().equals(request.getOrderId())) {
            throw new RuntimeException("Order ID mismatch");
        }

        String message = request.getOrderId()
                + "|" + request.getRazorpayPaymentId();

        String expectedSignature = generateSign(message);

        if (!expectedSignature.equals(request.getSignature())) {
            throw new RuntimeException("Invalid payment signature");
        }

        payment.setGatewayPaymentId(request.getRazorpayPaymentId());
        payment.setStatus("SUCCESS");

        payRepo.save(payment);

        return "Payment successful. Game purchased!";
    }

    
    // 3. Generate Signature
    private String generateSign(String message) {

        try {
            Mac mac = Mac.getInstance("HmacSHA256");

            SecretKeySpec key = new SecretKeySpec(
                    keySecret.getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256"
            );

            mac.init(key);

            byte[] hash = mac.doFinal(
                    message.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);

        } catch (Exception e) {
            throw new RuntimeException("Signature generation failed", e);
        }
    }
    
    
}
