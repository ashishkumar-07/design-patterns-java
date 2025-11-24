package com.designpatterns.creational.abstractfactory.ui.mac;

import com.designpatterns.creational.abstractfactory.ui.Checkbox;

public class MacCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Rendering a Mac-style checkbox");
    }

    @Override
    public void onCheck(boolean isChecked) {
        System.out.println("Mac checkbox " + (isChecked ? "checked" : "unchecked"));
    }
}
