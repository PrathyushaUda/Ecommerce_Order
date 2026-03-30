package com.service;

import com.model.Product;

public class InventoryService {
	  private ProductService productService;

	    public InventoryService(ProductService productService) {
	        this.productService = productService;
	    }

	    // Reserve stock when adding to cart
	    public synchronized boolean reserveStock(int productId, int qty) {

	        Product product = productService.getProduct(productId);

	        if(product == null) {
	            System.out.println("Product not found!");
	            return false;
	        }

	        if(product.getStock() < qty) {
	            System.out.println("Insufficient stock!");
	            return false;
	        }

	        product.setStock(product.getStock() - qty);
	        return true;
	    }

	    // Release stock when removed from cart or order fails
	    public synchronized void releaseStock(int productId, int qty) {

	        Product product = productService.getProduct(productId);

	        if(product != null) {
	            product.setStock(product.getStock() + qty);
	        }
	    }
}
