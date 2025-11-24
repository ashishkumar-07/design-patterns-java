package com.designpatterns.creational.abstractfactory.ui;

public enum OsType {
    WINDOWS,
    MAC;

    public static OsType getCurrentOs() {
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")) {
            return WINDOWS;
        } else if (os.contains("mac")) {
            return MAC;
        } else {
            throw new IllegalArgumentException("Unsupported OS: " + os);
        }
    }
}
