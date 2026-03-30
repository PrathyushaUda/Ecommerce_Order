package com.util;

import java.util.Random;

public class FailureSimulator {

    private static Random random = new Random();

    public static boolean simulatePaymentFailure() {
        return random.nextBoolean(); // true or false randomly
    }
}
