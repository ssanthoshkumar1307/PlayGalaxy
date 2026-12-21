package com.playgalaxy.commerce.repos;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.playgalaxy.commerce.models.Payment;

@Repository
public interface PaymentRepo extends MongoRepository<Payment, String> {
    	
}
