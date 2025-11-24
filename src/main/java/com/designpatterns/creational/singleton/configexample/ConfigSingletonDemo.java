package com.designpatterns.creational.singleton.configexample;

public class ConfigSingletonDemo {
    public static void main(String[] args) {
        ConfigManager config1 = ConfigManager.getInstance();
        ConfigManager config2 = ConfigManager.getInstance();

        // Both instances should be the same
        System.out.println("Are config instances the same? " + (config1 == config2));

        // Get some configuration values
        System.out.println("\nInitial configuration:");
        System.out.println("Database URL: " + config1.getConfigValue("database.url"));
        System.out.println("Server Port: " + config1.getConfigValue("server.port"));

        // Update a configuration
        System.out.println("\nUpdating configuration...");
        config1.setConfigValue("environment", "production");
        config1.setConfigValue("log.level", "debug");

        // Show all configurations
        config1.printAllConfigs();

        // The second instance will have the updated values
        System.out.println("Environment from config2: " + config2.getConfigValue("environment"));
    }
}
