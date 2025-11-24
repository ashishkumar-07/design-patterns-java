package com.designpatterns.creational.prototype;

/**
 * Concrete implementation of a shape document element.
 */
public class ShapeElement implements DocumentElement {
    private String content; // Shape type (circle, rectangle, etc.)
    private String color;
    private int x, y; // Position
    private int width, height;

    public ShapeElement(String content, String color, int x, int y, int width, int height) {
        this.content = content;
        this.color = color;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public DocumentElement clone() throws CloneNotSupportedException {
        return new ShapeElement(this.content, this.color, this.x, this.y, this.width, this.height);
    }

    @Override
    public void render() {
        System.out.printf("Rendering %s [%s] at (%d, %d) with size %dx%d, color: %s%n", 
                         content, content, x, y, width, height, color);
    }

    @Override
    public String getContent() {
        return content;
    }

    @Override
    public void setContent(String content) {
        this.content = content;
    }

    public void move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return String.format("ShapeElement{type='%s', color='%s', x=%d, y=%d, width=%d, height=%d}", 
                           content, color, x, y, width, height);
    }
}
