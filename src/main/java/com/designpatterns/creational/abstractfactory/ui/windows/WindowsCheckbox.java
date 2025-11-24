package com.designpatterns.creational.abstractfactory.ui.windows;

import com.designpatterns.creational.abstractfactory.ui.Checkbox;

public class WindowsCheckbox implements Checkbox {
    @Override
    public void render() {
        System.out.println("Rendering a Windows-style checkbox");
    }

    @Override
    public void onCheck(boolean isChecked) {
        System.out.println("Windows checkbox " + (isChecked ? "checked" : "unchecked"));
    }
}
