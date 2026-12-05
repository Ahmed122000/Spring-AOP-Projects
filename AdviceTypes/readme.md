# Spring AOP – Advice Types

## 📖 About

This project explores **Spring Aspect-Oriented Programming (AOP)** through practical implementations of different advice types.

The main objective is to understand how Spring AOP uses proxies to intercept method executions and apply additional behavior without changing the original business logic.

The project uses Spring's `ProxyFactory` to create proxies programmatically and attach different advice implementations to target objects.

## 🧠 Concepts Covered

### 1. Spring AOP Proxy

Spring AOP uses proxies to intercept method calls and apply additional behavior around the execution of target methods.

A proxy acts as an intermediary between the client and the actual target object.

Instead of calling the target directly, the client invokes methods through the proxy, allowing Spring to execute the configured advice.

### 2. ProxyFactory

Spring provides the `ProxyFactory` class to create proxies programmatically.

Example:

```java
AccountService target = new AccountServiceImpl();

ProxyFactory factory = new ProxyFactory(target);

factory.addAdvice(new LoggingBeforeAdvice());
factory.addAdvice(new LoggingAfterReturningAdvice());

AccountService proxy =
        (AccountService) factory.getProxy();

proxy.withdraw("acc-1", 100.0);
```

The `ProxyFactory` allows us to:

- Specify the target object.
- Register one or more advice implementations.
- Create a proxy that applies the configured advice.
- Invoke the target methods through the proxy.

### 3. Types of Advice

This project explores four important advice types provided by Spring AOP.

#### Before Advice

Executes before the target method.

Spring provides the `MethodBeforeAdvice` interface.

Common use cases:

- Logging method execution.
- Validating method arguments.
- Performing preliminary checks.

#### After Returning Advice

Executes after the target method completes successfully and returns normally.

Spring provides the `AfterReturningAdvice` interface.

Common use cases:

- Logging successful operations.
- Recording returned values.
- Performing additional operations after successful execution.

#### Throws Advice

Executes when the target method throws an exception.

Spring provides the `ThrowsAdvice` interface.

Common use cases:

- Logging exceptions.
- Monitoring failed operations.
- Performing additional exception-handling operations.

#### Around Advice

Provides control over the entire method execution.

Spring supports around advice through the `MethodInterceptor` interface from AOP Alliance.

Unlike other advice types, an interceptor can control whether the target method executes by calling `proceed()`.

It can also execute additional logic before and after the method invocation.

Common use cases:

- Measuring execution time.
- Logging method execution duration.
- Implementing additional execution controls.

## 🔄 General Execution Flow

```text
          Client
             |
             v
         AOP Proxy
             |
             v
       Before Advice
             |
             v
      Around Advice
             |
             v
       Target Method
             |
       +-----+-----+
       |           |
   Successful    Exception
       |           |
       v           v
 After Returning  Throws
    Advice        Advice
       |           |
       +-----+-----+
             |
             v
       Return to Client
```

**Note:** The actual execution order depends on the advice chain configuration. The diagram illustrates the conceptual roles rather than guaranteeing a specific ordering between all advice implementations.

## ⚙️ Technologies

- Java
- Maven
- Spring Framework 6.1.0
- Spring Context
- Spring AOP
- AOP Alliance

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
   cd Spring-AOP-Projects/AdviceTypes
   ```

3. Open the project as a Maven project in your IDE.

4. Allow Maven to download the required dependencies.

5. Run the main class.

## 🎯 Learning Outcomes

Through this project, I explored:

- How Spring AOP creates and uses proxies.
- How `ProxyFactory` configures a proxy around a target object.
- How different advice types intercept method execution.
- How to implement custom advice using Spring interfaces.
- How to separate cross-cutting concerns from the main business logic.

## 📌 Notes

This is an educational project focused on understanding Spring AOP fundamentals and advice implementations.

The examples are intentionally kept simple to make the underlying concepts easier to understand.
