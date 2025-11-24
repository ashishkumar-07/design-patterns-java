package com.designpatterns.creational.singleton.loggerexample;

public class ClassA {
    private static Logger logger = Logger.getInstance();

    public void doSomething() {
        logger.info("ClassA Logger Object ID :"+logger.hashCode());
        logger.info("ClassA is doing something");
        logger.debug("ClassA Debug information");
        logger.error("ClassA An error occurred!");
    }
}
