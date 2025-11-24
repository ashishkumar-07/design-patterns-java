# Factory Pattern

The Factory Method is a creational design pattern that provides an interface for creating objects in a superclass but allows subclasses to alter the type of objects that will be created.

## Overview

This pattern defines an interface for creating an object but lets subclasses decide which class to instantiate. It lets a class defer instantiation to subclasses, making the system more flexible and reusable.

## Structure

```mermaid
classDiagram
    class PaymentProcessor {
        <<interface>>
        +processPayment(amount: double)
    }
    
    class CreditCardProcessor {
        +processPayment(amount: double)
    }
    
    class PayPalProcessor {
        +processPayment(amount: double)
    }
    class PaymentProcessorFactory {
        +createProcessor(type: PaymentType): PaymentProcessor
    }
    
    class PaymentType {
        <<enumeration>>
        CREDIT_CARD
        PAYPAL
    }
    
    PaymentProcessor <|.. CreditCardProcessor
    PaymentProcessor <|.. PayPalProcessor
    PaymentProcessorFactory --> PaymentType
    PaymentProcessorFactory --> PaymentProcessor
```

## Key Components

1. **Product (PaymentProcessor)**: The interface for the type of objects the factory will create
2. **Concrete Products (CreditCardProcessor, PayPalProcessor)**: Implementations of the Product interface
3. **Factory (PaymentProcessorFactory)**: Contains the factory method for creating products
4. **Type Enum (PaymentType)**: Enumerates the types of products that can be created

## Implementation in This Project

### Core Components

- `PaymentProcessor` - Sealed interface defining the payment processing contract
- `CreditCardProcessor` - Processes credit card payments
- `PayPalProcessor` - Processes PayPal payments
- `PaymentType` - Enum representing different payment methods
- `PaymentProcessorFactory` - Creates the appropriate payment processor based on type
- `FactoryDemo` - Demonstrates the factory pattern usage

### Usage Example

```java
// Create the factory
PaymentProcessorFactory factory = new PaymentProcessorFactory();

// Create a credit card processor
PaymentProcessor creditCardProcessor = factory.createProcessor(PaymentType.CREDIT_CARD);
creditCardProcessor.processPayment(100.00);

// Create a PayPal processor
PaymentProcessor payPalProcessor = factory.createProcessor(PaymentType.PAYPAL);
payPalProcessor.processPayment(75.50);
```

## When to Use

- A class can't anticipate the class of objects it must create
- A class wants its subclasses to specify the objects it creates
- Classes delegate responsibility to one of several helper subclasses, and you want to localize the knowledge of which helper subclass is the delegate

## Benefits

- Eliminates the need to bind application-specific classes into your code
- The code only deals with the product interface, making it more flexible
- Makes the code more maintainable by centralizing the product creation code
- Follows the Open/Closed Principle by allowing new product types to be added without changing existing code

## Related Patterns

- **Abstract Factory**: Often implemented with Factory Methods
- **Template Method**: Factory methods are often called within Template Methods
- **Prototype**: Can be used to create and return product objects in the factory method

## Key Design Decisions

1. **Sealed Interface**: The `PaymentProcessor` is a sealed interface, ensuring that all implementations are known and controlled
2. **Type Safety**: Using an enum (`PaymentType`) for factory method parameters ensures type safety at compile-time
3. **Final Implementations**: Concrete product classes are marked as final to prevent further inheritance
4. **Simple Factory**: This implementation uses a simple factory rather than the full Factory Method pattern for simplicity, while still demonstrating the core concept of object creation encapsulation
