package com.designpatterns.creational.factory;

import com.designpatterns.creational.factory.payment.PaymentProcessor;
import com.designpatterns.creational.factory.payment.PaymentType;

public class FactoryDemo {
    public static void main(String[] args) {
        PaymentProcessorFactory factory = new PaymentProcessorFactory();
        
        // Process credit card payment
        PaymentProcessor creditCardProcessor = factory.createProcessor(PaymentType.CREDIT_CARD);
        creditCardProcessor.processPayment(100.00);
        
        // Process PayPal payment
        PaymentProcessor payPalProcessor = factory.createProcessor(PaymentType.PAYPAL);
        payPalProcessor.processPayment(75.50);
    }
}
