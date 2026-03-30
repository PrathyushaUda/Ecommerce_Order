package com.service;

import java.util.Random;

public class PaymentService {
	 private Random random = new Random();

	    public boolean processPayment(double amount) {

	        boolean success = random.nextBoolean();

	        if(success) {
	            System.out.println("Payment Successful!");
	        } else {
	            System.out.println("Payment Failed!");
	        }

	        return success;
	    }
}
