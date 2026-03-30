# Universal Pair: Multi-Field Generics (JavaBasics_Task_282_V0.1)

## 📖 Description
In data processing, we often work with coupled information, such as coordinates, key-value pairs, or ranges. This project demonstrates a **Generic Pair** pattern using the `DataPair<T>` class. By utilizing the same type parameter `T` for both fields, the class enforces a strict relationship: both elements in the pair must belong to the same type. This further solidifies the concept of compile-time type safety and shows how generic types integrate with class constructors.

## 📋 Requirements Compliance
- **Multi-Field Generics**: Implemented two private fields of the same generic type `T`.
- **Generic Constructor**: Created a constructor that ensures type consistency during object initialization.
- **Type-Safe Accessors**: Provided getter methods that return the specific type `T` without manual casting.
- **Clean Architecture**: Separated the data structure logic from the `PairLauncherApp`.

## 🚀 Architectural Stack
- Java 8+ (Generics, Constructors, Encapsulation)

## 🏗️ Implementation Details
- **DataPair<T>**: A reusable template for storing any two related objects of the same type.
- **PairLauncherApp**: The entry point demonstrating a string-based data pair.

## 📋 Expected result
```text
Hello World
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_282/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── DataPair.java
    │                 └── PairLauncherApp.java
    └── README.md

Code
```java
package com.yurii.pavlenko;

public class PairLauncherApp {

    public static void main(String[] args) {

        DataPair<String> pair = new DataPair<>("Hello", "World");

        System.out.println(pair.getFirst() + " " + pair.getSecond());
    }
}
```
```java
package com.yurii.pavlenko;

public class DataPair<T> {

    private T firstElement;
    private T secondElement;

    public DataPair(T first, T second) {
        this.firstElement = first;
        this.secondElement = second;
    }

    public T getFirst() {
        return firstElement;
    }

    public T getSecond() {
        return secondElement;
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
