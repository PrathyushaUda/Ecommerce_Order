package com.model;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	   private int userId;
	    private Map<Integer, CartItem> items = new HashMap<>();

	    public Cart(int userId) {
	        this.userId = userId;
	    }

	    public int getUserId() {
	        return userId;
	    }

	    public Map<Integer, CartItem> getItems() {
	        return items;
	    }
}
