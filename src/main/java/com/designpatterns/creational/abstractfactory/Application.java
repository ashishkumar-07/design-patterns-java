package com.designpatterns.creational.abstractfactory;

import com.designpatterns.creational.abstractfactory.ui.Button;
import com.designpatterns.creational.abstractfactory.ui.Checkbox;
import com.designpatterns.creational.abstractfactory.ui.GUIFactory;

public class Application {
    private final Button button;
    private final Checkbox checkbox;
    
    public Application(GUIFactory factory) {
        this.button = factory.createButton();
        this.checkbox = factory.createCheckbox();
    }
    
    public void render() {
        System.out.println("\nRendering application UI:");
        button.render();
        checkbox.render();
        
        System.out.println("\nSimulating user interaction:");
        button.onClick();
        checkbox.onCheck(true);
    }
}
