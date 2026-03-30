package com.service;

import java.util.HashMap;
import java.util.Map;

import com.model.Product;

public class ProductService {
	 private Map<Integer, Product> productMap = new HashMap<>();

	    public void addProduct(int id, String name, double price, int stock) {

	        if(productMap.containsKey(id)) {
	            System.out.println("Product ID already exists!");
	            return;
	        }

	        if(stock < 0) {
	            System.out.println("Stock cannot be negative!");
	            return;
	        }

	        Product product = new Product(id, name, price, stock);
	        productMap.put(id, product);

	        System.out.println("Product added successfully!");
	    }

	    public Product getProduct(int id) {
	        return productMap.get(id);
	    }

	    public void viewAllProducts() {

	        if(productMap.isEmpty()) {
	            System.out.println("No products available.");
	            return;
	        }

	        for(Product p : productMap.values()) {
	            System.out.println(p);
	        }
	    }

	    public Map<Integer, Product> getAllProducts() {
	        return productMap;
	    }
}
