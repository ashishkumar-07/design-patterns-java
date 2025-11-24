package com.designpatterns.creational.prototype;

/**
 * The Prototype interface that declares the clone method.
 */
public interface DocumentElement extends Cloneable {
    DocumentElement clone() throws CloneNotSupportedException;
    void render();
    String getContent();
    void setContent(String content);
}
