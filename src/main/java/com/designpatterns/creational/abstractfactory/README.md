# Abstract Factory Pattern

The Abstract Factory is a creational design pattern that lets you produce families of related objects without specifying their concrete classes.

## Overview

This pattern provides an interface for creating families of related or dependent objects without specifying their concrete classes. It's particularly useful when a system needs to be independent of how its products are created, composed, and represented.

## Structure

```mermaid
classDiagram
    class GUIFactory {
        <<interface>>
        +createButton(): Button
        +createCheckbox(): Checkbox
    }
    
    class WindowsFactory {
        +createButton(): Button
        +createCheckbox(): Checkbox
    }
    
    class MacFactory {
        +createButton(): Button
        +createCheckbox(): Checkbox
    }
    
    class Button {
        <<interface>>
        +render()
        +onClick()
    }
    
    class Checkbox {
        <<interface>>
        +render()
        +onCheck(boolean)
    }
    
    class WindowsButton
    class WindowsCheckbox
    class MacButton
    class MacCheckbox
    
    GUIFactory <|-- WindowsFactory
    GUIFactory <|-- MacFactory
    Button <|-- WindowsButton
    Button <|-- MacButton
    Checkbox <|-- WindowsCheckbox
    Checkbox <|-- MacCheckbox
    WindowsFactory --> WindowsButton
    WindowsFactory --> WindowsCheckbox
    MacFactory --> MacButton
    MacFactory --> MacCheckbox
    Application --> GUIFactory
    Application --> Button
    Application --> Checkbox
```

## Key Components

1. **Abstract Factory (GUIFactory)**: Declares an interface for operations that create abstract product objects
2. **Concrete Factories (WindowsFactory, MacFactory)**: Implements the operations to create concrete product objects
3. **Abstract Products (Button, Checkbox)**: Declares an interface for a type of product object
4. **Concrete Products (WindowsButton, MacButton, WindowsCheckbox, MacCheckbox)**: Implements the abstract product interface
5. **Client (Application)**: Uses only interfaces declared by Abstract Factory and Abstract Product classes

## Implementation in This Project

### Core Components

- `GUIFactory` - The abstract factory interface
- `WindowsFactory` - Creates Windows family of UI components
- `MacFactory` - Creates Mac family of UI components
- `Button` - Abstract product interface for buttons
- `Checkbox` - Abstract product interface for checkboxes
- `WindowsButton`, `MacButton` - Concrete button implementations
- `WindowsCheckbox`, `MacCheckbox` - Concrete checkbox implementations
- `AbstractGUIFactory` - Factory provider that returns the appropriate factory based on OS
- `OsType` - Enum representing different operating system types

### Usage Example

```java
// Get factory for Windows
GUIFactory windowsFactory = AbstractGUIFactory.getFactory(OsType.WINDOWS);

// Create application with Windows components
Application app = new Application(windowsFactory);
app.render();

// Or let it automatically detect the current OS
GUIFactory osFactory = AbstractGUIFactory.getFactory();
Application app2 = new Application(osFactory);
app2.render();
```

## When to Use

- A system should be independent of how its products are created, composed, and represented
- A system should be configured with one of multiple families of products
- A family of related product objects is designed to be used together, and you need to enforce this constraint
- You want to provide a class library of products, and you want to reveal just their interfaces, not their implementations

## Benefits

- Isolates concrete classes
- Makes exchanging product families easy
- Promotes consistency among products
- Supports the Open/Closed Principle (you can introduce new variants of products without breaking existing code)

## Related Patterns

- **Factory Method**: Often implemented with Abstract Factory
- **Singleton**: Often used with Abstract Factory
- **Prototype**: Can be used to create and return product objects in the abstract factory
