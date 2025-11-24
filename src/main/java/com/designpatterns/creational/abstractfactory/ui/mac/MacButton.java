package com.designpatterns.creational.abstractfactory.ui.mac;

import com.designpatterns.creational.abstractfactory.ui.Button;

public class MacButton implements Button {
    @Override
    public void render() {
        System.out.println("Rendering a Mac-style button");
    }

    @Override
    public void onClick() {
        System.out.println("Mac button clicked");
    }
}
