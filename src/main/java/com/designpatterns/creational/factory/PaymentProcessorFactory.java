package com.designpatterns.creational.factory;

import com.designpatterns.creational.factory.payment.PaymentProcessor;
import com.designpatterns.creational.factory.payment.CreditCardProcessor;
import com.designpatterns.creational.factory.payment.PayPalProcessor;
import com.designpatterns.creational.factory.payment.PaymentType;

public class PaymentProcessorFactory {
    public PaymentProcessor createProcessor(PaymentType type) {
        return switch (type) {
            case CREDIT_CARD -> new CreditCardProcessor();
            case PAYPAL -> new PayPalProcessor();
        };
    }
}
