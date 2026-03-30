package com.service;

import java.util.HashMap;
import java.util.Map;

import com.model.Cart;
import com.model.CartItem;
import com.model.Product;

public class CartService {
	  private Map<Integer, Cart> cartMap = new HashMap<>();
	    private InventoryService inventoryService;
	    private ProductService productService;

	    public CartService(InventoryService inventoryService, ProductService productService) {
	        this.inventoryService = inventoryService;
	        this.productService = productService;
	    }

	    private Cart getCart(int userId) {

	        if(!cartMap.containsKey(userId)) {
	            cartMap.put(userId, new Cart(userId));
	        }

	        return cartMap.get(userId);
	    }

	    public void addToCart(int userId, int productId, int qty) {

	        if(!inventoryService.reserveStock(productId, qty)) {
	            return;
	        }

	        Product product = productService.getProduct(productId);
	        Cart cart = getCart(userId);

	        cart.getItems().put(productId, new CartItem(product, qty));

	        System.out.println("Item added to cart!");
	    }

	    public void removeFromCart(int userId, int productId) {

	        Cart cart = getCart(userId);

	        if(!cart.getItems().containsKey(productId)) {
	            System.out.println("Item not found in cart!");
	            return;
	        }

	        int qty = cart.getItems().get(productId).getQuantity();
	        inventoryService.releaseStock(productId, qty);

	        cart.getItems().remove(productId);

	        System.out.println("Item removed from cart!");
	    }

	    public void viewCart(int userId) {

	        Cart cart = getCart(userId);

	        if(cart.getItems().isEmpty()) {
	            System.out.println("Cart is empty.");
	            return;
	        }

	        for(CartItem item : cart.getItems().values()) {
	            System.out.println(item.getProduct().getName() +
	                    " | Qty: " + item.getQuantity());
	        }
	    }

	    public Cart getUserCart(int userId) {
	        return getCart(userId);
	    }

	    public void clearCart(int userId) {
	        getCart(userId).getItems().clear();
	    }
}
