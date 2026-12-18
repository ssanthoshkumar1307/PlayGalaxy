package com.playgalaxy.commerce.controllers;

//import java.awt.List;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.playgalaxy.commerce.services.WishlistService;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {
	@Autowired
	private WishlistService wishlistService;
	
	@GetMapping("/viewAll")
	public List<List<String>> viewWishlist(@RequestParam String userId){
		return wishlistService.viewWishlist(userId);
	}

}
