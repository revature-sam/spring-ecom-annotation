package com.revature.spring.ecomannotations;
public class CreditCard implements PaymentMethod {
    public String processPayment() {
        return "Paid with Credit Card";
    }
}
