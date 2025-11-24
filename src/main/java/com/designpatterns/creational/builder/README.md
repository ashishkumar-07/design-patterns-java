# Builder Design Pattern

The Builder is a creational design pattern that lets you construct complex objects step by step. It allows you to produce different types and representations of an object using the same construction code.

## Intent

- Separate the construction of a complex object from its representation
- Allow the same construction process to create different representations
- Provide better control and clearer code for object construction

## Structure

```
┌─────────────────┐       ┌─────────────────┐
│     Director    │       │     Builder     │
├─────────────────┤       ├─────────────────┤
│ + construct()   │──────>│ + buildPartA()  │
└─────────────────┘       │ + buildPartB()  │
                          │ + getResult()   │
                          └────────┬────────┘
                                   ▲
                                   │
                  ┌────────────────┴────────────────┐
                  │                                 │
    ┌─────────────────────┐           ┌─────────────────────┐
    │  ConcreteBuilder1   │           │  ConcreteBuilder2   │
    ├─────────────────────┤           ├─────────────────────┤
    │ + buildPartA()      │           │ + buildPartA()      │
    │ + buildPartB()      │           │ + buildPartB()      │
    │ + getResult()       │           │ + getResult()       │
    └─────────────────────┘           └─────────────────────┘
```

## Real-World Usage Examples

1. **Java's `StringBuilder` and `StringBuffer`**
   ```java
   StringBuilder builder = new StringBuilder();
   String result = builder.append("Hello")
                        .append(" ")
                        .append("World")
                        .toString();
   ```

2. **Document Builders** (e.g., HTML/XML Builders)
   - Used in libraries like JSoup for HTML parsing
   - Apache's XML builder libraries

3. **Test Data Builders**
   - Creating complex test objects with only relevant fields
   - Improving test readability and maintainability

4. **HTTP Request Builders**
   ```java
   HttpRequest request = HttpRequest.newBuilder()
       .uri(URI.create("https://api.example.com/data"))
       .header("Content-Type", "application/json")
       .GET()
       .build();
   ```

5. **UI Component Builders**
   - Android's `AlertDialog.Builder`
   - JavaFX/Swing component builders

## Example Implementation: User Builder

### Problem
Creating a `User` object with many optional parameters can lead to:
- Telescoping constructors
- Inconsistent object state
- Hard-to-read client code

### Solution: Builder Pattern

```java
// Create a basic user
User basicUser = new User.Builder("johndoe", "john@example.com").build();

// Create a user with all fields
User fullUser = new User.Builder("janesmith", "jane@example.com")
    .firstName("Jane")
    .lastName("Smith")
    .dateOfBirth(LocalDate.of(1990, 5, 15))
    .addRole("ADMIN")
    .addRole("DEVELOPER")
    .isActive(true)
    .build();
```

### Key Benefits in This Example

1. **Readability**
   - Clear, self-documenting code
   - Method chaining for fluent API

2. **Immutability**
   - `User` objects are immutable once created
   - Thread-safe by design

3. **Flexibility**
   - Different representations using same construction process
   - Easy to add new optional parameters

4. **Validation**
   - Input validation in the builder
   - Ensures valid object creation

5. **Maintainability**
   - Changes to `User` class don't affect existing client code
   - Easy to make fields required/optional

## When to Use

- When an object needs to be created with many optional components
- When you want to create different representations of the same object
- When you need to ensure the constructed object is immutable
- When you want to make the construction process more intuitive

## Related Patterns

- **Abstract Factory**: Builders often build a Composite pattern
- **Prototype**: Builders might use prototypes to create parts
- **Step Builder**: A variation of Builder that guides the user through the construction process step by step
