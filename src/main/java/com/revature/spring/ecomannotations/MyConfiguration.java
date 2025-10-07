package com.revature.spring.ecomannotations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.revature.spring.ecomannotations")
public class MyConfiguration {
    @Bean
    public CreditCard myCreditCard() {
        return new CreditCard();
    }
    @Bean
    public PayPal myPayPal() {
        return new PayPal();
    }

}
