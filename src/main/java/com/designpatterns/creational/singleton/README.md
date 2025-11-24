# Singleton Pattern

## Overview
The Singleton pattern ensures that a class has only one instance and provides a global point of access to that instance. This is particularly useful when exactly one object is needed to coordinate actions across the system.

## Common Usages
- **Logging**: A single logging instance to write logs to a file
- **Configuration Management**: Managing application-wide configuration settings
- **Database Connections**: Managing a single database connection pool
- **Caching**: Maintaining a single cache instance
- **Thread Pools**: Managing a pool of worker threads

## Examples

### 1. Logger Example
A thread-safe logging utility that writes logs to both console and a file.

#### Class Diagram
```mermaid
classDiagram
    class Logger {
        -instance: Logger
        -LOG_FILE: String
        -formatter: DateTimeFormatter
        -Logger()
        +getInstance() Logger
        +log(level: String, message: String)
        +info(message: String)
        +error(message: String)
        +debug(message: String)
    }
    
    class ClassA {
        -logger: Logger
        +doSomething()
    }
    
    class ClassB {
        -logger: Logger
        +doSomething()
    }
    
    ClassA --> Logger : uses
    ClassB --> Logger : uses
```

#### Key Features
- Thread-safe singleton implementation
- Multiple log levels (INFO, ERROR, DEBUG)
- Writes to both console and file
- Consistent logging format with timestamps

### 2. Configuration Manager Example
A centralized configuration management system for application settings.

#### Class Diagram
```mermaid
classDiagram
    class ConfigManager {
        -instance: ConfigManager
        -configMap: Map<String, String>
        -ConfigManager()
        +getInstance() ConfigManager
        +getConfigValue(key: String) String
        +setConfigValue(key: String, value: String)
        +printAllConfigs()
        -loadDefaultConfigurations()
    }
    
    class ConfigSingletonDemo {
        +main(args: String[])
    }
    
    ConfigSingletonDemo --> ConfigManager : uses
```

#### Key Features
- Centralized configuration management
- Thread-safe singleton implementation
- Default configuration loading
- Runtime configuration updates
- Clean API for accessing and modifying settings

## When to Use
- When you need exactly one instance of a class
- When you need controlled access to that instance
- When you want to maintain a single point of access to a shared resource

## Implementation Notes
- Use lazy initialization for resource-intensive objects
- Consider thread safety in multi-threaded environments
- Be cautious with serialization and reflection as they can break the singleton pattern
- Consider using dependency injection for better testability
- `java.lang.Runtime#getRuntime()`
- `java.awt.Desktop#getDesktop()`
- `java.lang.System#getSecurityManager()`

## Related Patterns
- **Abstract Factory**, **Builder**, and **Prototype** can use Singleton in their implementation.
- **Facade** objects are often Singletons because only one Facade object is required.
- **State** objects are often Singletons.
