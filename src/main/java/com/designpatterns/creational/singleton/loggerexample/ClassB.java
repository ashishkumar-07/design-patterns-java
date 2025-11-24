package com.designpatterns.creational.singleton.loggerexample;

public class ClassB {
    private static Logger logger = Logger.getInstance();

    public void doSomething() {
        logger.info("ClassB Logger Object ID :"+logger.hashCode());
        logger.info("ClassB is doing something");
        logger.debug("ClassB Debug information");
        logger.error("ClassB An error occurred!");
    }
}
