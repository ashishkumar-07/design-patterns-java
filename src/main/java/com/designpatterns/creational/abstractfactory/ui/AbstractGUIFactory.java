package com.designpatterns.creational.abstractfactory.ui;

import com.designpatterns.creational.abstractfactory.ui.mac.MacFactory;
import com.designpatterns.creational.abstractfactory.ui.windows.WindowsFactory;

public class AbstractGUIFactory {

    public static GUIFactory getFactory(OsType os) {
        return switch (os) {
            case WINDOWS -> new WindowsFactory();
            case MAC -> new MacFactory();
        };
    }

    public static GUIFactory getFactory() {
        return getFactory(OsType.getCurrentOs());
    }
}
