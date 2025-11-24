package com.designpatterns.creational.prototype;

/**
 * Concrete implementation of an image document element.
 */
public class ImageElement implements DocumentElement {
    private String content; // Could be a file path or base64 encoded image
    private int width;
    private int height;
    private String format;

    public ImageElement(String content, int width, int height, String format) {
        this.content = content;
        this.width = width;
        this.height = height;
        this.format = format;
    }

    @Override
    public DocumentElement clone() throws CloneNotSupportedException {
        return new ImageElement(this.content, this.width, this.height, this.format);
    }

    @Override
    public void render() {
        System.out.printf("Rendering image [%s] with dimensions %dx%d, format: %s%n", 
                         content, width, height, format);
    }

    @Override
    public String getContent() {
        return content;
    }

    @Override
    public void setContent(String content) {
        this.content = content;
    }

    public void resize(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public String toString() {
        return String.format("ImageElement{source='%s', width=%d, height=%d, format='%s'}", 
                           content, width, height, format);
    }
}
