package com.designpatterns.creational.abstractfactory.ui.windows;

import com.designpatterns.creational.abstractfactory.ui.GUIFactory;
import com.designpatterns.creational.abstractfactory.ui.Button;
import com.designpatterns.creational.abstractfactory.ui.Checkbox;

public class WindowsFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }
}
