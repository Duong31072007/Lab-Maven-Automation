package com.lab;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ShippingCalculator {
    private static final Logger logger = LoggerFactory.getLogger(ShippingCalculator.class);

    public double calculate(double weight, String type) {
        logger.info("Đang tính phí: Trọng lượng={}, Loại={}", weight, type);

        if (weight <= 0) {
            logger.error("Trọng lượng không hợp lệ!");
            throw new IllegalArgumentException("Weight must be positive");
        }

        if ("EXPRESS".equalsIgnoreCase(type)) return weight * 5000 + 20000;
        if ("STANDARD".equalsIgnoreCase(type)) return weight * 3000;

        throw new IllegalArgumentException("Unknown type: " + type);
    }

    public static void main(String[] args) {
        ShippingCalculator calc = new ShippingCalculator();
        System.out.println("Result: " + calc.calculate(5, "STANDARD"));
    }
}