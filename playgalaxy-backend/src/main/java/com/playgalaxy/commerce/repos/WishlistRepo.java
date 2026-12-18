package com.playgalaxy.commerce.repos;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class WishlistRepo {
	
   public List<List<String>> viewWishlist(String userId){
	   return Arrays.asList(
			   Arrays.asList("ssvdfv","dfsdjnnvfjdn","42242460"),
			   Arrays.asList("dcdnc","omdwm","562525")
			   );
			   
   }
}
