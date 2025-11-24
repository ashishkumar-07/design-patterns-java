# Prototype Design Pattern

[![Maven](https://img.shields.io/maven-central/v/org.example/design-patterns?style=for-the-badge)](https://mvnrepository.com/)
[![Java](https://img.shields.io/badge/Java-17+-blue?style=for-the-badge&logo=java&logoColor=white)](https://www.oracle.com/java/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg?style=for-the-badge)](https://opensource.org/licenses/MIT)

The Prototype pattern is a creational design pattern that allows you to create new objects by copying existing ones, rather than creating new instances from scratch. This is particularly useful when the construction of a new object is inefficient or complex.

The Prototype pattern is a creational design pattern that allows you to create new objects by copying existing ones, rather than creating new instances from scratch. This is particularly useful when the construction of a new object is inefficient or complex.

## When to Use
- When the classes to instantiate are specified at runtime
- When you want to avoid building a class hierarchy of factories
- When instances of a class can have one of only a few different combinations of state

## Real-world Examples
1. **Java's Cloneable Interface**: The built-in way to implement object cloning in Java
2. **Game Development**: Creating multiple instances of game objects (enemies, bullets, etc.)
3. **Document Editors**: Copy-paste functionality for complex objects
4. **Browser DOM**: The `Element.cloneNode()` method in web development

## Implementation

### Participants
- **Prototype**: Declares an interface for cloning itself
- **ConcretePrototype**: Implements the cloning operation
- **Client**: Creates a new object by asking a prototype to clone itself

### Example Scenario: Document Editor
In this example, we'll implement a simple document editor that can create copies of different types of document elements (text, image, shape).

## Maven Project Setup

This project uses Maven for dependency management and build automation. The project structure follows the standard Maven directory layout.

### Prerequisites
- Java 17 or later
- Maven 3.6.0 or later

### Building the Project

To compile and package the project, run:

```bash
mvn clean package
```

### Running the Example

After building, you can run the example with:

```bash
mvn exec:java -Dexec.mainClass="com.designpatterns.creational.prototype.PrototypeDemo"
```

Or directly using Java:

```bash
java -cp target/classes com.designpatterns.creational.prototype.PrototypeDemo
```

### Running Tests

To run the tests:

```bash
mvn test
```

## Project Structure

```
src/
└── main/
    └── java/
        └── com/
            └── designpatterns/
                └── creational/
                    └── prototype/
                        ├── DocumentElement.java
                        ├── TextElement.java
                        ├── ImageElement.java
                        ├── ShapeElement.java
                        └── PrototypeDemo.java
```

## UML Diagram

Here's a UML class diagram showing the Prototype pattern implementation with `TextElement` as an example:

```mermaid
classDiagram
    %% DocumentElement Interface
    class DocumentElement {
        <<interface>>
        +clone() DocumentElement
        +render() void
        +getContent() String
        +setContent(content: String) void
    }

    %% TextElement Class
    class TextElement {
        -String content
        -String font
        -int size
        +TextElement(String, String, int)
        +clone() DocumentElement
        +render() void
        +getContent() String
        +setContent(String) void
        +setFont(String) void
        +setSize(int) void
        +toString() String
    }

    %% Relationship
    DocumentElement <|.. TextElement : implements

    %% Note
    note for TextElement "The Prototype pattern allows TextElement to create new instances by cloning existing ones, which is more efficient than creating new objects from scratch."
```

## Output
When you run the demo, you'll see output similar to the following, demonstrating how different document elements are cloned and modified independently:

```
Creating prototype elements...

Cloning and modifying text element:
Original: TextElement{content='Sample Text', font='Arial', size=12}
Cloned  : TextElement{content='Modified Text', font='Times New Roman', size=14}

Cloning and modifying image element:
Original: ImageElement{source='/images/sample.jpg', width=100, height=100, format='JPEG'}
Cloned  : ImageElement{source='/images/sample.jpg', width=200, height=150, format='JPEG'}

Cloning and modifying shape element:
Original: ShapeElement{type='Rectangle', color='Blue', x=0, y=0, width=100, height=50}
Cloned  : ShapeElement{type='Rectangle', color='Red', x=50, y=30, width=100, height=50}

Rendering all elements:
Rendering text [Sample Text] with font Arial, size 12
Rendering text [Modified Text] with font Times New Roman, size 14
Rendering image [/images/sample.jpg] with dimensions 100x100, format: JPEG
Rendering image [/images/sample.jpg] with dimensions 200x150, format: JPEG
Rendering Rectangle [Rectangle] at (0, 0) with size 100x50, color: Blue
Rendering Rectangle [Rectangle] at (50, 30) with size 100x50, color: Red
```

This output demonstrates how the Prototype pattern allows us to create new objects by cloning existing ones, and how modifications to the cloned objects don't affect the original prototypes.
