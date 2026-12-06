# Spring AOP – Annotation-Based Aspects

## 📖 About

This project demonstrates **Aspect-Oriented Programming (AOP)** using Spring Framework and AspectJ annotations.

Unlike manually creating proxies using `ProxyFactory`, this project explores how Spring can automatically create proxies and apply additional behavior to Spring-managed objects through declarative aspects.

The project focuses on two practical applications of AOP:

1. **Logging:** Intercepting method executions to monitor application behavior.
2. **Caching:** Storing method results to avoid unnecessary executions and invalidating cached data when the underlying data changes.

It also explores how to control the execution order of multiple aspects.

The goal is to understand how Spring AOP separates cross-cutting concerns from business logic.

---

# 📚 Table of Contents

- [1. Understanding AOP](#1-understanding-aop)
- [2. AOP Terminology](#2-aop-terminology)
- [3. How Spring AOP Works](#3-how-spring-aop-works)
- [4. Enabling Spring AOP](#4-enabling-spring-aop)
- [5. Creating an Aspect](#5-creating-an-aspect)
- [6. Pointcut Expressions](#6-pointcut-expressions)
- [7. Logging Aspect](#7-logging-aspect)
- [8. Caching Aspect](#8-caching-aspect)
- [9. Custom Annotations](#9-custom-annotations)
- [10. Controlling Aspect Execution Order](#10-controlling-aspect-execution-order)
- [11. ProceedingJoinPoint](#11-proceedingjoinpoint)
- [12. Complete Execution Flow](#12-complete-execution-flow)
- [13. Important Spring AOP Limitations](#13-important-spring-aop-limitations)
- [14. Technologies](#14-technologies)
- [15. Learning Outcomes](#15-learning-outcomes)

---

# 1. Understanding AOP

Aspect-Oriented Programming is a programming paradigm that complements Object-Oriented Programming.

In OOP, we organize our application around objects and classes.

However, some functionalities are needed across multiple classes and application layers.

For example:

- Logging
- Caching
- Security
- Transaction management
- Performance monitoring

These functionalities are called **Cross-Cutting Concerns**.

### The Problem Without AOP

Imagine having three services:

```java
class AccountService {
    public void withdraw() {
        // Logging
        // Business logic
        // Logging
    }
}

class ProductService {
    public void updateProduct() {
        // Logging
        // Business logic
        // Logging
    }
}

class OrderService {
    public void createOrder() {
        // Logging
        // Business logic
        // Logging
    }
}
```

We end up repeating logging functionality across multiple classes.

This creates unnecessary code duplication and makes maintenance harder.

### The Solution: AOP

Instead of implementing logging inside every service, we create a separate class responsible for logging.

Spring AOP automatically applies this behavior to selected methods.

```text
              Application
                   |
       +-----------+-----------+
       |           |           |
    Account      Product      Order
    Service      Service     Service
       |           |           |
       +-----------+-----------+
                   |
              Spring AOP
                   |
             Logging Aspect
```

The business logic remains independent of the logging implementation.

---

# 2. AOP Terminology

Before exploring the implementation, let's understand the fundamental terminology.

| Term | Meaning |
|---|---|
| Aspect | A module containing cross-cutting functionality. |
| Advice | The actual action executed by an aspect. |
| Join Point | A point during program execution where advice can be applied. |
| Pointcut | An expression that selects the join points where advice should execute. |
| Target | The original object whose methods are being intercepted. |
| Proxy | An object that intercepts method calls and delegates them to the target. |
| Weaving | The process of applying aspects to the target object. |

**Important:** Spring AOP supports method execution join points. It uses runtime proxy-based weaving.

---

# 3. How Spring AOP Works

Spring AOP uses proxies to intercept method calls.

When Spring creates a bean that needs advice, it creates a proxy around the original object.

Instead of calling the original object directly, the client communicates with the proxy.

```text
             Client
                |
                v
           Spring Proxy
                |
                v
          Logging Aspect
                |
                v
          Caching Aspect
                |
                v
          Target Object
                |
                v
          Business Logic
```

The proxy allows Spring to execute additional behavior before, after, or around the original method execution.

This is why the target object doesn't need to know anything about logging or caching.

---

# 4. Enabling Spring AOP

Spring needs to know that it should process aspects and create the necessary proxies.

This is done using:

```java
@EnableAspectJAutoProxy
```

Example:

```java
@Configuration
@ComponentScan("org.example")
@EnableAspectJAutoProxy
public class AppConfig {
}
```

### What does `@EnableAspectJAutoProxy` do?

It enables Spring's annotation-based AOP support.

It allows Spring to:

1. Discover registered aspect beans.
2. Identify advice annotations.
3. Match pointcuts against eligible Spring beans.
4. Create proxies for objects that need advice.
5. Apply the configured advice when methods are invoked through those proxies.

**Important:** Using `@Aspect` alone does not activate Spring AOP. AOP support must be enabled, and the aspect must be registered as a Spring bean.

---

# 5. Creating an Aspect

An aspect is simply a class responsible for implementing a cross-cutting concern.

Spring uses two important annotations:

### `@Aspect`

Imported from:

```java
import org.aspectj.lang.annotation.Aspect;
```

Marks a class as an aspect.

### `@Component`

Imported from:

```java
import org.springframework.stereotype.Component;
```

Registers the class as a Spring-managed bean.

Example:

```java
@Aspect
@Component
public class LoggingAspects {

}
```

Why do we need both?

- `@Aspect` tells Spring that this class contains aspect definitions.
- `@Component` allows Spring's component scanning to discover and register the class.

---

# 6. Pointcut Expressions

A pointcut determines which methods should be intercepted.

Spring AOP uses AspectJ pointcut expressions to select method executions.

Consider:

```java
execution(* org.example.service.*.*(..))
```

Let's break it down:

| Part | Meaning |
|---|---|
| `execution` | Matches method execution join points. |
| First `*` | Any return type. |
| `org.example.service` | Target package. |
| Second `*` | Any class directly inside the package. |
| Third `*` | Any method name. |
| `(..)` | Any number of arguments and any argument types. |

Therefore:

```java
execution(* org.example.service.*.*(..))
```

Matches methods belonging to classes directly inside `org.example.service`, regardless of their return types or arguments.

### More Pointcut Examples

Match all methods in a particular class:

```java
execution(* org.example.service.AccountService.*(..))
```

Match a particular method:

```java
execution(* org.example.service.AccountService.getBalance(..))
```

Match methods with a specific name:

```java
execution(* *.deposit(..))
```

Match methods annotated with a custom annotation:

```java
@annotation(org.example.annotation.Cachable)
```

Pointcuts are important because they determine where the advice will be applied.

---

# 7. Logging Aspect

The first practical application is logging.

Instead of adding logging statements inside every service method, we create a separate aspect.

The `LoggingAspects` class demonstrates four different advice annotations.

## 7.1 Before Advice – `@Before`

Executes before the target method.

```java
@Before("execution(* org.example.service.*.*(..))")
public void logBefore(JoinPoint jp) {

    System.out.println(
        "Starting Execution: " +
        jp.getSignature().getName()
    );
}
```

### Understanding `JoinPoint`

`JoinPoint` provides information about the intercepted method execution.

Some useful methods:

| Method | Purpose |
|---|---|
| `getSignature()` | Returns information about the intercepted method. |
| `getArgs()` | Returns the arguments passed to the method. |
| `getTarget()` | Returns the original target object. |
| `getThis()` | Returns the proxy object. |

For example:

```java
jp.getSignature().getName()
```

Returns the intercepted method's name.

And:

```java
Arrays.toString(jp.getArgs())
```

Returns a readable representation of its arguments.

## 7.2 After Advice – `@After`

Executes after the target method finishes, regardless of whether it completes successfully or throws an exception.

```java
@After("execution(* org.example.service.*.*(..))")
public void logAfter(JoinPoint jp) {

    System.out.println(
        "Finished Execution: " +
        jp.getSignature().getName()
    );
}
```

Think of it as a `finally` block.

It executes after normal completion and exceptional completion.

## 7.3 After Returning Advice – `@AfterReturning`

Executes only when the target method completes successfully.

It can also access the returned value.

```java
@AfterReturning(
    pointcut = "execution(* org.example.service.*.*(..))",
    returning = "result"
)
public void logAfterReturning(
        JoinPoint jp,
        Object result) {

    System.out.println(
        "Method returned: " + result
    );
}
```

### Understanding `returning`

The `returning` attribute binds the target method's returned value to the advice parameter.

Here:

```java
returning = "result"
```

Must match the parameter name:

```java
Object result
```

This allows us to inspect the returned value without modifying the original method.

## 7.4 After Throwing Advice – `@AfterThrowing`

Executes when the target method throws an exception.

```java
@AfterThrowing(
    pointcut = "execution(* org.example.service.*.*(..))",
    throwing = "ex"
)
public void logAfterThrowing(
        JoinPoint jp,
        Exception ex) {

    System.out.println(
        "Exception occurred: " + ex.getMessage()
    );
}
```

### Understanding `throwing`

Similar to `returning`, the `throwing` attribute binds the thrown exception to an advice parameter.

This is useful for logging failures without placing try-catch blocks inside every service method.

### Logging Advice Summary

| Annotation | When does it execute? |
|---|---|
| `@Before` | Before the target method. |
| `@After` | After the target method, whether successful or exceptional. |
| `@AfterReturning` | After successful execution. |
| `@AfterThrowing` | When the target method throws an exception. |

---

# 8. Caching Aspect

The second practical application is caching.

Caching allows us to store method results and reuse them instead of executing the same operation repeatedly.

Imagine a service method:

```java
public double getBalance() {
    // Retrieve balance from database
}
```

Calling this method repeatedly might involve unnecessary database operations.

We can use AOP to intercept this method and return a previously stored result.

The project implements this idea using:

- `CachingAspects`
- `HashMap`
- `@Around`
- `ProceedingJoinPoint`
- A custom `@Cachable` annotation

## 8.1 Understanding `@Around`

Unlike the previous advice types, `@Around` gives us control over the entire method execution.

It can:

- Execute logic before the target method.
- Decide whether the target method should execute.
- Execute the target method.
- Modify the returned result.
- Handle exceptions.

Example:

```java
@Around("@annotation(org.example.annotation.Cachable)")
public Object checkCache(
        ProceedingJoinPoint pjp) throws Throwable {

    // Check cache

    // Execute target method if necessary

    // Return result
}
```

Notice that we use `ProceedingJoinPoint` instead of `JoinPoint`.

Why?

Because `ProceedingJoinPoint` provides the `proceed()` method, which allows us to continue the original method execution.

## 8.2 Understanding the Cache Logic

The caching aspect uses a map to store previously calculated results.

Conceptually:

```java
Map<String, Object> cache = new HashMap<>();
```

The key identifies the cached operation, while the value stores its result.

The caching process follows these steps:

**Step 1: Intercept the method**

Spring intercepts methods annotated with `@Cachable`.

**Step 2: Generate a cache key**

The implementation uses the target class and method identity to identify the cached balance.

Conceptually:

```java
String key =
    pjp.getTarget().getClass().getName()
    + ".getBalance";
```

**Step 3: Check the cache**

```java
if (cache.containsKey(key)) {
    return cache.get(key);
}
```

If the result already exists, return it immediately.

The original method is not executed.

**Step 4: Execute the original method**

If the result does not exist:

```java
Object result = pjp.proceed();
```

This invokes the original target method.

**Step 5: Store the result**

```java
cache.put(key, result);
```

Now the result is available for subsequent calls.

### Cache Execution Flow

```text
          Client
             |
             v
       Caching Aspect
             |
             v
       Cache contains key?
          /       \
        YES        NO
         |          |
         v          v
    Return Cache  proceed()
       Result        |
                     v
                Target Method
                     |
                     v
                Store Result
                     |
                     v
                Return Result
```

This is a simple implementation of method-result caching.

---

# 9. Custom Annotations

Instead of writing a pointcut expression for every method that needs caching, we can create a custom annotation.

The project uses:

```java
@Cachable
```

A custom annotation can be defined as follows:

```java
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Cachable {
}
```

### Understanding the annotations

#### `@Retention(RetentionPolicy.RUNTIME)`

Specifies that the annotation must remain available at runtime.

This is important because Spring needs to inspect the annotation when applying the pointcut.

#### `@Target(ElementType.METHOD)`

Restricts the annotation to methods.

This means we cannot use it on classes or fields.

### Using the Annotation

We can annotate a service method:

```java
@Cachable
public double getBalance() {
    // Business logic
}
```

Then the caching aspect can target it using:

```java
@Around("@annotation(org.example.annotation.Cachable)")
```

This means:

Intercept methods carrying the `@Cachable` annotation.

The advantage is that the service developer does not need to know how the caching mechanism works.

They only need to mark the method.

---

# 10. Cache Invalidation

Caching introduces another problem.

What happens when the original data changes?

Imagine the following sequence:

1. The user calls `getBalance()`.
2. The result is stored in the cache.
3. The user deposits money.
4. The user calls `getBalance()` again.

If we don't invalidate the previous cached result, the application might return an outdated balance.

This is where cache invalidation comes in.

The project handles this by intercepting methods that modify the balance, such as:

- `deposit()`
- `withdraw()`

The invalidation logic follows this sequence:

```text
        Client
           |
           v
     Deposit / Withdraw
           |
           v
       AOP Advice
           |
           v
      proceed()
           |
           v
    Target Method
           |
           v
   Method Successful?
           |
           v
    Remove Cached Value
```

The important detail is that the cache should only be invalidated after the modifying operation succeeds.

Conceptually:

```java
Object result = pjp.proceed();

cache.remove(key);

return result;
```

If `proceed()` throws an exception, the removal statement is never reached.

This prevents invalidating cached data when the underlying operation fails.

**Why invalidate instead of updating the cache?**

Because the next call to `getBalance()` can retrieve the latest value from the original data source and store it again.

This is a simple cache invalidation strategy.

---

# 11. ProceedingJoinPoint

`ProceedingJoinPoint` is one of the most important concepts when working with `@Around`.

It extends `JoinPoint` and provides additional control over method execution.

The most important method is:

```java
pjp.proceed();
```

It continues the intercepted invocation.

Consider:

```java
@Around("somePointcut()")
public Object aroundAdvice(
        ProceedingJoinPoint pjp) throws Throwable {

    System.out.println("Before");

    Object result = pjp.proceed();

    System.out.println("After");

    return result;
}
```

Execution:

```text
Before
   |
   v
Original Method
   |
   v
After
   |
   v
Return Result
```

### Important Methods

| Method | Purpose |
|---|---|
| `proceed()` | Continues the original method invocation. |
| `getArgs()` | Returns method arguments. |
| `getSignature()` | Provides method signature information. |
| `getTarget()` | Returns the target object. |

**Important:** If an around advice does not call `proceed()`, the original method will not execute through that invocation.

This is exactly how the caching aspect can return a cached result without executing the original method.

---

# 12. Controlling Aspect Execution Order

What happens when multiple aspects intercept the same method?

For example, suppose both logging and caching apply to `getBalance()`.

Which one executes first?

Spring provides:

```java
@Order
```

It controls the precedence of aspects.

Example:

```java
@Aspect
@Component
@Order(1)
public class LoggingAspects {
}
```

```java
@Aspect
@Component
@Order(2)
public class CachingAspects {
}
```

A lower order value means higher precedence.

Therefore, the logging aspect has higher precedence than the caching aspect.

### Understanding the Execution Order

For nested advice:

```text
Logging Aspect (Order 1)
          |
          v
Caching Aspect (Order 2)
          |
          v
     Target Method
```

The higher-precedence aspect enters first and exits last.

Conceptually:

```text
Logging - Before
    |
    v
Caching - Before
    |
    v
Target Method
    |
    v
Caching - After
    |
    v
Logging - After
```

This is important because aspect ordering can change the behavior of your application.

For example, with logging outside caching, logging can observe calls even when the caching aspect returns a cached result without executing the target method.

---

# 13. Important Spring AOP Limitations

Understanding what Spring AOP cannot do is just as important as understanding what it can do.

### 1. Spring AOP Uses Proxies

Spring AOP is proxy-based.

It uses JDK Dynamic Proxies or CGLIB proxies depending on the configuration and target.

### 2. Only Spring-Managed Beans Are Advised

Creating an object manually using:

```java
AccountService service = new AccountService();
```

does not automatically make it eligible for Spring AOP.

The object must be managed by the Spring container and accessed through its proxy.

### 3. Self-Invocation Problem

Consider:

```java
public void methodA() {
    methodB();
}

public void methodB() {
    // Business logic
}
```

If `methodA()` calls `methodB()` directly using `this`, the internal call bypasses the Spring proxy.

Therefore, advice applied to `methodB()` will generally not execute for that self-invocation.

### 4. Method Execution Join Points

Spring AOP focuses on method execution.

It does not provide the full range of join points supported by AspectJ weaving.

### 5. Cache Thread Safety

The educational caching implementation uses `HashMap`.

Since Spring beans are singleton by default, multiple threads may access the same cache concurrently.

For concurrent applications, consider using `ConcurrentHashMap` or a proper caching solution.

---

# 14. Technologies

- Java 27
- Spring Framework 6.1.0
- Spring AOP
- AspectJ Weaver 1.9.20.1
- Maven
- Java Reflection concepts

---

# 15. Learning Outcomes

Through this project, I explored:

- Understanding Aspect-Oriented Programming.
- Understanding cross-cutting concerns.
- Creating aspects using `@Aspect` and `@Component`.
- Enabling annotation-based AOP using `@EnableAspectJAutoProxy`.
- Writing pointcut expressions.
- Implementing `@Before`, `@After`, `@AfterReturning`, and `@AfterThrowing`.
- Understanding the difference between `JoinPoint` and `ProceedingJoinPoint`.
- Implementing caching using `@Around`.
- Creating custom annotations to identify methods that need additional behavior.
- Implementing cache invalidation.
- Controlling multiple aspects using `@Order`.
- Understanding how Spring AOP proxies work internally.

---

## 📌 Final Notes

This project is part of my journey learning the Spring Framework and understanding how AOP works internally.

The examples are intentionally educational, focusing on understanding the execution flow and the responsibilities of each annotation rather than building a production-ready caching or logging framework.

The main takeaway is that **AOP allows us to add behavior to existing application components without mixing that behavior with their business logic.**
