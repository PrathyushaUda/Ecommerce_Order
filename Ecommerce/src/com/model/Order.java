package com.model;

import java.util.Map;

public class Order {
	 private int orderId;
	    private int userId;
	    private Map<Integer, CartItem> items;
	    private double totalAmount;
	    private OrderStatus status;

	    public Order(int orderId, int userId, Map<Integer, CartItem> items, double totalAmount) {
	        this.orderId = orderId;
	        this.userId = userId;
	        this.items = items;
	        this.totalAmount = totalAmount;
	        this.status = OrderStatus.CREATED;
	    }

	    public int getOrderId() {
	        return orderId;
	    }

	    public int getUserId() {
	        return userId;
	    }

	    public Map<Integer, CartItem> getItems() {
	        return items;
	    }

	    public double getTotalAmount() {
	        return totalAmount;
	    }

	    public OrderStatus getStatus() {
	        return status;
	    }

	    public void setStatus(OrderStatus status) {
	        this.status = status;
	    }
}
