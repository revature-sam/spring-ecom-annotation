package com.revature.spring.ecomannotations;

public class PayPal implements PaymentMethod {
    public String processPayment() {
        return "Paid with PayPal";
    }
}
