package com.util;

public class IdGenerator {
	 private static int productId = 100;
	    private static int userId = 1;
	    private static int orderId = 1000;

	    public static int generateProductId() {
	        return productId++;
	    }

	    public static int generateUserId() {
	        return userId++;
	    }

	    public static int generateOrderId() {
	        return orderId++;
	    }
}
