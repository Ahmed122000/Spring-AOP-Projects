# JDK Dynamic Proxy

## 📖 About

This project demonstrates Java's built-in **Dynamic Proxy** mechanism using the Java Reflection API.

The main objective is to understand how Java can intercept method calls at runtime and execute additional logic without modifying the original target class.

Dynamic Proxy is one of the fundamental concepts behind understanding proxy-based frameworks such as Spring AOP.

## 🧠 Concepts Covered

### 1. Proxy Pattern

The Proxy Pattern provides an intermediary object that controls access to another object (the target).

Instead of interacting directly with the target object, the client communicates with the proxy, which can perform additional operations before delegating the request.

### 2. JDK Dynamic Proxy

Java provides the `java.lang.reflect.Proxy` class to create proxy instances dynamically at runtime.

Unlike manually implementing a proxy class, JDK Dynamic Proxy generates an implementation of the specified interfaces.

The main method used is:

```java
Proxy.newProxyInstance(
    classLoader,
    interfaces,
    invocationHandler
);
```

Its arguments are:

- `classLoader`: The class loader used to define the proxy class.
- `interfaces`: The interfaces implemented by the generated proxy.
- `invocationHandler`: The handler responsible for intercepting method calls.

### 3. InvocationHandler

The `InvocationHandler` interface is responsible for handling method invocations made through the proxy.

It provides the following method:

```java
Object invoke(
    Object proxy,
    Method method,
    Object[] args
) throws Throwable;
```

Whenever a method is called through the proxy, Java delegates the invocation to the handler's `invoke()` method.

The handler can:

- Execute additional logic before the target method.
- Delegate execution to the original target object using reflection.
- Execute additional logic after the target method.
- Handle exceptions thrown during execution.

### 4. Method Invocation Using Reflection

The original target method can be invoked using:

```java
method.invoke(target, args);
```

Where:

- `target` is the original object.
- `method` represents the method being invoked.
- `args` contains the arguments passed by the caller.

This allows the handler to intercept method calls and delegate their execution to the original object.

## 🔄 Execution Flow

The general execution flow is:

```text
Client
  |
  v
Proxy Object
  |
  v
InvocationHandler.invoke()
  |
  |-- Execute additional logic
  |
  |-- Invoke target method using Reflection
  |
  |-- Execute additional logic
  |
  v
Return result to Client
```

## ⚙️ Technologies

- Java
- Java Reflection API
- JDK Dynamic Proxy

## 🚀 Running the Project

### Prerequisites

- JDK 27
- Apache Maven

### Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/Ahmed122000/Spring-AOP-Projects.git
   ```

2. Navigate to the project:

   ```bash
   cd Spring-AOP-Projects/JDKDynamicProxy
   ```

3. Open the project in your Java IDE.

4. Run the main class.

## ⚠️ Important Notes

JDK Dynamic Proxy works with interfaces. The generated proxy implements the interfaces provided during its creation.

It does not directly proxy arbitrary concrete classes.

This is an important distinction when comparing JDK Dynamic Proxy with other proxy mechanisms, such as CGLIB.

## 🎯 Learning Outcome

Through this project, I explored how method calls can be intercepted at runtime using Java's built-in proxy mechanism.

Understanding the relationship between the proxy, invocation handler, and target object provides a foundation for understanding how proxy-based AOP frameworks work.
