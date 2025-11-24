package com.designpatterns.creational.prototype;

/**
 * Demo class to demonstrate the Prototype pattern.
 */
public class PrototypeDemo {
    public static void main(String[] args) {
        try {
            // Create prototype instances
            System.out.println("Creating prototype elements...");
            TextElement textPrototype = new TextElement("Sample Text", "Arial", 12);
            ImageElement imagePrototype = new ImageElement("/images/sample.jpg", 100, 100, "JPEG");
            ShapeElement shapePrototype = new ShapeElement("Rectangle", "Blue", 0, 0, 100, 50);

            // Clone and modify text element
            System.out.println("\nCloning and modifying text element:");
            TextElement clonedText = (TextElement) textPrototype.clone();
            clonedText.setContent("Modified Text");
            clonedText.setFont("Times New Roman");
            clonedText.setSize(14);
            
            System.out.println("Original: " + textPrototype);
            System.out.println("Cloned  : " + clonedText);

            // Clone and modify image element
            System.out.println("\nCloning and modifying image element:");
            ImageElement clonedImage = (ImageElement) imagePrototype.clone();
            clonedImage.resize(200, 150);
            
            System.out.println("Original: " + imagePrototype);
            System.out.println("Cloned  : " + clonedImage);

            // Clone and modify shape element
            System.out.println("\nCloning and modifying shape element:");
            ShapeElement clonedShape = (ShapeElement) shapePrototype.clone();
            clonedShape.move(50, 30);
            clonedShape.setColor("Red");
            
            System.out.println("Original: " + shapePrototype);
            System.out.println("Cloned  : " + clonedShape);

            // Demonstrate rendering
            System.out.println("\nRendering all elements:");
            textPrototype.render();
            clonedText.render();
            imagePrototype.render();
            clonedImage.render();
            shapePrototype.render();
            clonedShape.render();

        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
    }
}
