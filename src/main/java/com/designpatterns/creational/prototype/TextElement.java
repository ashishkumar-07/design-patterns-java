package com.designpatterns.creational.prototype;

/**
 * Concrete implementation of a text document element.
 */
public class TextElement implements DocumentElement {
    private String content;
    private String font;
    private int size;

    public TextElement(String content, String font, int size) {
        this.content = content;
        this.font = font;
        this.size = size;
    }

    @Override
    public DocumentElement clone() throws CloneNotSupportedException {
        return new TextElement(this.content, this.font, this.size);
    }

    @Override
    public void render() {
        System.out.printf("Rendering text [%s] with font %s, size %d%n", 
                         content, font, size);
    }

    @Override
    public String getContent() {
        return content;
    }

    @Override
    public void setContent(String content) {
        this.content = content;
    }

    public void setFont(String font) {
        this.font = font;
    }

    public void setSize(int size) {
        this.size = size;
    }

    @Override
    public String toString() {
        return String.format("TextElement{content='%s', font='%s', size=%d}", 
                           content, font, size);
    }
}
