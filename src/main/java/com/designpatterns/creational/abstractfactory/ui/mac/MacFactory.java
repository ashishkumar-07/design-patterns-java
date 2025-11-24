package com.designpatterns.creational.abstractfactory.ui.mac;

import com.designpatterns.creational.abstractfactory.ui.GUIFactory;
import com.designpatterns.creational.abstractfactory.ui.Button;
import com.designpatterns.creational.abstractfactory.ui.Checkbox;

public class MacFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}
