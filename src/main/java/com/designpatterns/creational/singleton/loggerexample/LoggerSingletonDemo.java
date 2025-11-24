package com.designpatterns.creational.singleton.loggerexample;

public class LoggerSingletonDemo {
    public static void main(String[] args) {
        ClassA classA = new ClassA();
        ClassB classB = new ClassB();

        classA.doSomething();
        classB.doSomething();
    }
}
