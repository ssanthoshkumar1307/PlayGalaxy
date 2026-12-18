package com.playgalaxy.commerce.dtos;

public class PaymentRequest {
	
	private String userId;
	private String gameId;
	private double amount;
	
	public PaymentRequest(String userId, String gameId, double amount) {
		this.userId = userId;
		this.gameId = gameId;
		this.amount = amount;
	}
	
	public PaymentRequest() {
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
	public double getAmound() {
		return amount;
	}
	public void setAmound(double amount) {
		this.amount = amount;
	}
	
	
	
}
