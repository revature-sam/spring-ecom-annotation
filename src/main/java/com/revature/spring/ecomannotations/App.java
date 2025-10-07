package com.revature.spring.ecomannotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(MyConfiguration.class);
        // get beans
        PaymentProcessor processor = (PaymentProcessor) context.getBean("PaymentProcessor");
        CreditCard cc = (CreditCard) context.getBean("myCreditCard");
        processor.setPaymentMethod(cc);
        processor.pay();

        PayPal pp = (PayPal) context.getBean("myPayPal");
        processor.setPaymentMethod(pp);
        processor.pay();

        // close the context
        ((ConfigurableApplicationContext) context).close(); 

    }
}
