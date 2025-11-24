package com.designpatterns.creational.abstractfactory;

import com.designpatterns.creational.abstractfactory.ui.AbstractGUIFactory;
import com.designpatterns.creational.abstractfactory.ui.GUIFactory;
import com.designpatterns.creational.abstractfactory.ui.OsType;

public class AbstractFactoryDemo {
    public static void main(String[] args) {
        // Create and run Windows application
        System.out.println("=== Windows Application ===");
        GUIFactory windowsFactory = AbstractGUIFactory.getFactory(OsType.WINDOWS);
        Application windowsApp = new Application(windowsFactory);
        windowsApp.render();
        
        // Create and run Mac application
        System.out.println("\n=== Mac Application ===");
        GUIFactory macFactory = AbstractGUIFactory.getFactory(OsType.MAC);
        Application macApp = new Application(macFactory);
        macApp.render();

        // Create and run current system
        System.out.println("\n=== Current System Application ===");
        GUIFactory osFactory = AbstractGUIFactory.getFactory();
        Application app = new Application(osFactory);
        app.render();
    }
}
