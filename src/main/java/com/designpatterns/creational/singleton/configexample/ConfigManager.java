package com.designpatterns.creational.singleton.configexample;

import java.util.HashMap;
import java.util.Map;

public class ConfigManager {
    private static ConfigManager instance;
    private final Map<String, String> configMap;

    /**
     * Private constructor to prevent instantiation
     */
    private ConfigManager() {
        configMap = new HashMap<>();
        loadDefaultConfigurations();
    }

    public static synchronized ConfigManager getInstance() {
        if (instance == null) {
            instance = new ConfigManager();
        }
        return instance;
    }

    private void loadDefaultConfigurations() {
        // In a real application, these would be loaded from a config file or environment variables
        configMap.put("database.url", "jdbc:mysql://localhost:3306/mydb");
        configMap.put("database.username", "admin");
        configMap.put("server.port", "8080");
        configMap.put("environment", "development");
        configMap.put("log.level", "info");
    }

    public String getConfigValue(String key) {
        return configMap.get(key);
    }

    public void setConfigValue(String key, String value) {
        configMap.put(key, value);
    }

    public void printAllConfigs() {
        System.out.println("\n=== Current Configuration ===");
        configMap.forEach((key, value) -> 
            System.out.println(key + " = " + value));
        System.out.println("===========================\n");
    }
}
