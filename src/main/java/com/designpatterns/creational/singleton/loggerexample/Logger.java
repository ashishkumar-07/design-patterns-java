package com.designpatterns.creational.singleton.loggerexample;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {
    private static Logger instance;
    private static final String LOG_FILE = "application.log";
    private final DateTimeFormatter formatter;

    private Logger() {
        // Private constructor to prevent instantiation
        this.formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }

    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String level, String message) {
        String logEntry = String.format("[%s] %s: %s%n",
            LocalDateTime.now().format(formatter), 
            level.toUpperCase(),
            message);
        
        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            writer.write(logEntry);
            writer.flush();
        } catch (IOException e) {
            System.err.println("Error writing to log file: " + e.getMessage());
        }
        
        // Also print to console for demonstration
        System.out.print(logEntry);
    }

    // Convenience methods for different log levels
    public void info(String message) {
        log("INFO", message);
    }

    public void error(String message) {
        log("ERROR", message);
    }

    public void debug(String message) {
        log("DEBUG", message);
    }
}
