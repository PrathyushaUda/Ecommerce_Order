package com.service;

import java.util.HashMap;
import java.util.Map;

import com.model.Cart;
import com.model.CartItem;
import com.model.Order;
import com.model.OrderStatus;

public class OrderService {

    private Map<Integer, Order> orderMap = new HashMap<>();
    private int orderCounter = 1000;

    private CartService cartService;
    private PaymentService paymentService;
    private InventoryService inventoryService;

    public OrderService(CartService cartService,
                        PaymentService paymentService,
                        InventoryService inventoryService) {

        this.cartService = cartService;
        this.paymentService = paymentService;
        this.inventoryService = inventoryService;
    }

    public void placeOrder(int userId) {

        Cart cart = cartService.getUserCart(userId);

        if(cart.getItems().isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        double total = 0;

        for(CartItem item : cart.getItems().values()) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        int orderId = orderCounter++;

        Order order = new Order(orderId, userId,
                new HashMap<>(cart.getItems()), total);

        orderMap.put(orderId, order);

        System.out.println("Order created. Total = ₹" + total);

        if(paymentService.processPayment(total)) {

            order.setStatus(OrderStatus.PAID);
            cartService.clearCart(userId);

        } else {

            order.setStatus(OrderStatus.FAILED);

            for(CartItem item : cart.getItems().values()) {
                inventoryService.releaseStock(
                        item.getProduct().getProductId(),
                        item.getQuantity());
            }
        }
    }

    public void cancelOrder(int orderId) {

        Order order = orderMap.get(orderId);

        if(order == null) {
            System.out.println("Order not found!");
            return;
        }

        if(order.getStatus() == OrderStatus.CANCELLED) {
            System.out.println("Order already cancelled!");
            return;
        }

        order.setStatus(OrderStatus.CANCELLED);

        for(CartItem item : order.getItems().values()) {
            inventoryService.releaseStock(
                    item.getProduct().getProductId(),
                    item.getQuantity());
        }

        System.out.println("Order cancelled & stock restored!");
    }

    public void viewAllOrders() {

        if(orderMap.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        for(Order order : orderMap.values()) {
            System.out.println("OrderID: " + order.getOrderId()
                    + " | User: " + order.getUserId()
                    + " | Total: ₹" + order.getTotalAmount()
                    + " | Status: " + order.getStatus());
        }
    }
}
