package com.playgalaxy.commerce.services;

//import java.awt.List;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.playgalaxy.commerce.repos.WishlistRepo;

@Service
public class WishlistService {
	@Autowired
    private WishlistRepo wishRepo;
    
    public List<List<String>> viewWishlist(String userId){
    	return wishRepo.viewWishlist(userId);
    }
}
