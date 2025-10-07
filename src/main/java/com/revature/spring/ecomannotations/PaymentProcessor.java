package com.revature.spring.ecomannotations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("PaymentProcessor")
public class PaymentProcessor {

    private PaymentMethod paymentMethod;

    @Autowired
    public PaymentProcessor(@Qualifier("myCreditCard") PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Autowired
    public void setPaymentMethod(@Qualifier("myPayPal") PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }   

    public void pay() {
        System.out.println(paymentMethod.processPayment());
    }



}
