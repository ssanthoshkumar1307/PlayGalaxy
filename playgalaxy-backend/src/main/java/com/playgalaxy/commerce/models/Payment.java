package com.playgalaxy.commerce.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "payments")
public class Payment {

	@Id
	private String paymentId;
	
	private String userId;
	private String gameId;
	private double amount;
	private String status;
	private String createdAt;
	
	private String orderId;
	private String gatewayPaymentId;
	
	
	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getGatewayPaymentId() {
		return gatewayPaymentId;
	}

	public void setGatewayPaymentId(String gatewayPaymentId) {
		this.gatewayPaymentId = gatewayPaymentId;
	}

	
	public Payment() {
		
	}
	

	public Payment(String paymentId, String userId, String gameId, double amount, String status, String createdAt,
			String orderId, String gatewayPaymentId) {
		super();
		this.paymentId = paymentId;
		this.userId = userId;
		this.gameId = gameId;
		this.amount = amount;
		this.status = status;
		this.createdAt = createdAt;
		this.orderId = orderId;
		this.gatewayPaymentId = gatewayPaymentId;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getGameId() {
		return gameId;
	}

	public void setGameId(String gameId) {
		this.gameId = gameId;
	}

	public double getAmount() {
		return amount;
	}

	public String getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(String createdAt) {
		this.createdAt = createdAt;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	
	
	
}
