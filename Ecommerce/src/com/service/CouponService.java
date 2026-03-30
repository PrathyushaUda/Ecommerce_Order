package com.service;

public class CouponService {
	public double applyCoupon(double total, String couponCode) {

        if(couponCode == null || couponCode.isEmpty())
            return total;

        if(couponCode.equalsIgnoreCase("SAVE10")) {
            return total * 0.90;
        }

        if(couponCode.equalsIgnoreCase("FLAT200")) {
            return total - 200;
        }

        return total;
    }
}
