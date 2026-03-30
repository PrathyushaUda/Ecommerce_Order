package com.model;

public class Product {
	 private int productId;
	    private String name;
	    private double price;
	    private int stock;

	    public Product(int productId, String name, double price, int stock) {
	        this.productId = productId;
	        this.name = name;
	        this.price = price;
	        this.stock = stock;
	    }

	    public int getProductId() {
	        return productId;
	    }

	    public String getName() {
	        return name;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public synchronized int getStock() {
	        return stock;
	    }

	    public synchronized void setStock(int stock) {
	        this.stock = stock;
	    }

	    @Override
	    public String toString() {
	        return productId + " | " + name + " | ₹" + price + " | Stock: " + stock;
	    }
}
