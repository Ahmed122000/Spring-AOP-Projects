# Spring AOP Projects

A collection of Java projects exploring **Aspect-Oriented Programming (AOP)** and the proxy mechanisms used to intercept method calls and apply additional behavior without modifying the original business logic.

These projects are part of my journey learning the Spring Framework, focusing on understanding how proxies work internally and how Spring AOP uses them to implement cross-cutting concerns.

## 📚 Projects

This repository contains two independent Maven projects:

### 1. JDK Dynamic Proxy

**Location:** `JDKDynamicProxy/`

Explores Java's built-in Dynamic Proxy mechanism using the Reflection API.

Topics covered:

- Understanding the Proxy design pattern.
- Creating dynamic proxies using `Proxy.newProxyInstance()`.
- Understanding the `InvocationHandler` interface.
- Intercepting method calls through the `invoke()` method.
- Delegating method execution to the original target object.
- Applying additional behavior before and after method execution.

### 2. Spring AOP – Advice Types

**Location:** `AdviceTypes/`

Explores Spring AOP and its different advice types using Spring's proxy infrastructure.

Topics covered:

- Understanding Spring AOP proxies.
- Creating proxies programmatically using `ProxyFactory`.
- Applying multiple advice implementations to a target object.
- Understanding different types of advice:
  - Before Advice
  - After Returning Advice
  - Throws Advice
  - Around Advice (Method Interceptor)
- Separating cross-cutting concerns from business logic.
- Observing how advice affects method execution.

## 🛠️ Technologies

- Java
- Maven
- Spring Framework
- Spring AOP
- Java Reflection API
- JDK Dynamic Proxy

## 🎯 Learning Objectives

The main goal of this repository is to understand:

1. How method interception works using dynamic proxies.
2. How an invocation handler controls method execution.
3. How Spring AOP builds on proxy-based interception.
4. How different advice types affect the execution flow.
5. How to separate cross-cutting concerns such as logging and execution-time measurement from business logic.

## 🚀 Getting Started

Each project is an independent Maven project.

### Prerequisites

- JDK 27 (as configured in the Maven compiler properties).
- Apache Maven.
- IntelliJ IDEA or another Java IDE.

### Running a Project

1. Clone the repository:

   ```bash
   git clone https://github.com/Ahmed122000/Spring-AOP-Projects.git
   ```

2. Navigate to the project you want to explore:

   ```bash
   cd Spring-AOP-Projects/JDKDynamicProxy
   ```

   Or:

   ```bash
   cd Spring-AOP-Projects/AdviceTypes
   ```

3. Open the project as a Maven project in your IDE.

4. Run its main class.

## 📁 Repository Structure

```text
Spring-AOP-Projects/
│
├── JDKDynamicProxy/
│   ├── src/
│   └── pom.xml
│
├── AdviceTypes/
│   ├── src/
│   └── pom.xml
│
├── README.md
└── LICENSE
```

## 📌 Notes

These projects are educational implementations intended to explore AOP concepts step by step. They are not intended to represent complete production applications.

Each project focuses on a particular aspect of proxy-based programming and interception.

## 👨‍💻 Author

**Ahmed Hesham**

- GitHub: [Ahmed122000](https://github.com/Ahmed122000)
- LinkedIn: [Ahmed Hesham](https://www.linkedin.com/in/eng-ahmed-hesham24/)
