package com.Main;

import java.util.Scanner;

import com.service.CartService;
import com.service.InventoryService;
import com.service.OrderService;
import com.service.PaymentService;
import com.service.ProductService;

public class EcommerceApp {

	public static void main(String[] args) {
		

		        Scanner sc = new Scanner(System.in);

		        // Services
		        ProductService productService = new ProductService();
		        InventoryService inventoryService = new InventoryService(productService);
		        CartService cartService = new CartService(inventoryService, productService);
		        PaymentService paymentService = new PaymentService();
		        OrderService orderService = new OrderService(cartService, paymentService, inventoryService);

		        int userId = 1;

		        while (true) {

		            System.out.println("\n===== E-Commerce Console Application =====");
		            System.out.println("1. Add Product");
		            System.out.println("2. View Products");
		            System.out.println("3. Add to Cart");
		            System.out.println("4. View Cart");
		            System.out.println("5. Place Order");
		            System.out.println("6. View Orders");
		            System.out.println("7. Exit");

		            System.out.print("Enter choice: ");
		            int choice = sc.nextInt();

		            switch (choice) {

		                case 1:
		                    System.out.print("Enter Product ID: ");
		                    int id = sc.nextInt();
		                    sc.nextLine();

		                    System.out.print("Enter Product Name: ");
		                    String name = sc.nextLine();

		                    System.out.print("Enter Price: ");
		                    double price = sc.nextDouble();

		                    System.out.print("Enter Stock: ");
		                    int stock = sc.nextInt();

		                    productService.addProduct(id, name, price, stock);
		                    break;

		                case 2:
		                    productService.viewAllProducts();
		                    break;

		                case 3:
		                    System.out.print("Enter Product ID: ");
		                    int pid = sc.nextInt();

		                    System.out.print("Enter Quantity: ");
		                    int qty = sc.nextInt();

		                    cartService.addToCart(userId, pid, qty);
		                    break;

		                case 4:
		                    cartService.viewCart(userId);
		                    break;

		                case 5:
		                    orderService.placeOrder(userId);
		                    break;

		                case 6:
		                    orderService.viewAllOrders();
		                    break;

		                case 7:
		                    System.out.println("Thank you for using the app!");
		                    return;

		                default:
		                    System.out.println("Invalid choice!");
		            }
		        }
	}

}
