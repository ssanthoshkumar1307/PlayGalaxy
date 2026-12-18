package com.playgalaxy.commerce.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.playgalaxy.commerce.dtos.PaymentRequest;
import com.playgalaxy.commerce.dtos.PaymentResponse;
import com.playgalaxy.commerce.dtos.PaymentVerifyRequest;
import com.playgalaxy.commerce.services.PaymentService;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

	@Autowired
	private PaymentService payServ;
	
	@PostMapping("/buy")
	public PaymentResponse buyGame(@RequestBody PaymentRequest payRequest) {
		
		return payServ.buyGame(payRequest.getUserId(),payRequest.getGameId(),payRequest.getAmound());
	}
	
	@PostMapping("/verify")
	public String verifyPayment(@RequestBody PaymentVerifyRequest payRequest) {
		return payServ.verifyPayment(payRequest);
	}
	
	
	
//	@GetMapping("/history")
//	public List<List<String>> viewHistory(@RequestBody ){
//		return payServ.viewHistory();
//	}
}
