# Chapter 28: Java Coding Standards

This chapter covers essential Java coding standards, best practices, and conventions used in professional Java development. Following these standards ensures code readability, maintainability, and consistency across projects.

## Java Coding Standards Overview

Coding standards are guidelines for writing clean, readable, and maintainable code. They cover naming conventions, code formatting, documentation, error handling, and best practices.

## Files Overview

### 1. JavaCodingStandards.java
**Standards Covered:**
- Naming conventions
- Code formatting
- Exception handling
- Documentation (JavaDoc)
- Constants vs magic numbers
- Good vs bad practices

**Key Concepts:**
- Professional code structure
- Readability and maintainability
- Industry best practices
- Common pitfalls to avoid

## Core Standards

### 1. Naming Conventions

#### Classes and Interfaces
- **PascalCase:** `UserAccountManager`, `PaymentProcessor`
- **Descriptive names:** Avoid abbreviations unless widely known
- **Noun-based:** Classes represent entities/concepts

#### Methods
- **camelCase:** `calculateTotal()`, `processPayment()`
- **Verb-based:** Methods perform actions
- **Boolean methods:** `isActive()`, `hasPermission()`, `canProcess()`

#### Variables and Fields
- **camelCase:** `userName`, `accountBalance`
- **Descriptive:** `totalAmount` not `ta`
- **Boolean:** `isActive`, `hasPermission`

#### Constants
- **UPPER_SNAKE_CASE:** `MAX_RETRY_ATTEMPTS`, `DEFAULT_TIMEOUT`
- **Final static fields**

### 2. Code Formatting

#### Indentation
- **4 spaces** per indentation level (or 2 spaces consistently)
- **Consistent** across the entire codebase
- **IDE settings** should enforce this

#### Line Length
- **Maximum 120 characters** per line
- **Break long lines** appropriately
- **Readability** over line length limits

#### Bracing Style
```java
// Good: Opening brace on same line
public void method() {
    if (condition) {
        doSomething();
    }
}

// Avoid: Opening brace on new line
public void method()
{
    if (condition)
    {
        doSomething();
    }
}
```

#### Spacing
- **One space** around operators: `a + b`, `x = y`
- **No space** after method names: `method()` not `method ()`
- **Spaces** in control structures: `if (condition)` not `if(condition)`

### 3. Exception Handling

#### Checked vs Unchecked Exceptions
- **Checked exceptions:** For recoverable errors (IOException, SQLException)
- **Unchecked exceptions:** For programming errors (IllegalArgumentException, NullPointerException)

#### Exception Handling Best Practices
```java
try {
    // Risky operation
    processData(data);
} catch (SpecificException e) {
    // Handle specific exception
    log.error("Specific error occurred", e);
    handleSpecificError(e);
} catch (Exception e) {
    // Handle general exceptions
    log.error("Unexpected error", e);
    throw new ApplicationException("Operation failed", e);
} finally {
    // Always execute cleanup
    cleanupResources();
}
```

#### Custom Exceptions
- **Extend appropriate base classes**
- **Provide meaningful messages**
- **Include cause when wrapping**

### 4. Documentation

#### JavaDoc Standards
```java
/**
 * Class description explaining purpose and usage.
 *
 * @author Developer Name
 * @version 1.0
 * @since 2026
 */
public class MyClass {

    /**
     * Method description explaining what it does.
     *
     * @param parameter description of parameter
     * @return description of return value
     * @throws ExceptionName description of when exception is thrown
     */
    public ReturnType methodName(ParameterType parameter) throws ExceptionName {
        // Implementation
    }
}
```

#### Documentation Guidelines
- **Classes and interfaces:** Purpose, usage, examples
- **Methods:** What it does, parameters, return values, exceptions
- **Fields:** Purpose and constraints
- **Keep updated:** Documentation should match implementation

### 5. Constants and Magic Numbers

#### Use Constants Instead of Magic Numbers
```java
// Bad: Magic numbers
if (status == 200) {
    return "OK";
}

// Good: Named constants
public static final int HTTP_OK = 200;
if (status == HTTP_OK) {
    return "OK";
}
```

#### Constant Declaration
- **Group related constants** together
- **Use meaningful names**
- **Document purpose** if not obvious

## Running the Examples

```bash
javac Chapter28_JavaCodingStandards/JavaCodingStandards.java
java -cp . Chapter28_JavaCodingStandards.JavaCodingStandards
```

## Code Quality Tools

### Static Analysis Tools
- **Checkstyle:** Enforces coding standards
- **PMD:** Finds common programming flaws
- **SpotBugs:** Detects bug patterns
- **SonarQube:** Comprehensive code quality analysis

### IDE Integration
- **Eclipse:** Built-in code formatting
- **IntelliJ IDEA:** Advanced code inspections
- **VS Code:** Extensions for Java standards

## Common Code Smells to Avoid

### 1. Long Methods
- **Limit:** 30 lines maximum
- **Solution:** Extract methods, use helper functions

### 2. Large Classes
- **Limit:** 500 lines maximum
- **Solution:** Split into smaller, focused classes

### 3. Duplicate Code
- **Solution:** Extract common functionality
- **DRY Principle:** Don't Repeat Yourself

### 4. Long Parameter Lists
- **Limit:** 3-4 parameters maximum
- **Solution:** Use parameter objects, builder pattern

### 5. Primitive Obsession
- **Solution:** Create domain objects instead of using primitives

## Performance Considerations

### 1. String Concatenation
```java
// Bad: Inefficient in loops
String result = "";
for (String item : items) {
    result += item; // Creates new String each time
}

// Good: Use StringBuilder
StringBuilder builder = new StringBuilder();
for (String item : items) {
    builder.append(item);
}
String result = builder.toString();
```

### 2. Collection Sizing
```java
// Good: Pre-size collections when size is known
List<String> list = new ArrayList<>(expectedSize);
Map<String, Object> map = new HashMap<>(expectedSize);
```

### 3. Null Checks
```java
// Good: Defensive programming
public void process(String data) {
    if (data == null || data.trim().isEmpty()) {
        throw new IllegalArgumentException("Data cannot be null or empty");
    }
    // Process data
}
```

## Testing Standards

### Unit Test Naming
- **MethodName_StateUnderTest_ExpectedBehavior**
- **Example:** `calculateTotal_EmptyCart_ReturnsZero()`

### Test Structure
```java
@Test
public void methodName_Condition_ExpectedResult() {
    // Arrange
    setupTestData();

    // Act
    Result actual = methodUnderTest(input);

    // Assert
    assertEquals(expected, actual);
}
```

## Industry Standards

### Oracle Java Code Conventions
- Official Sun/Oracle guidelines
- Widely adopted in enterprise Java
- Comprehensive coding standards

### Google Java Style Guide
- Google's internal Java standards
- Focus on readability and consistency
- Used by many open-source projects

### Spring Framework Conventions
- Spring Boot and Spring Framework standards
- Emphasis on annotation usage
- Convention over configuration

## Best Practices Summary

1. **Follow naming conventions** consistently
2. **Write self-documenting code** with meaningful names
3. **Handle exceptions appropriately** with proper messages
4. **Document public APIs** with JavaDoc
5. **Use constants** instead of magic numbers
6. **Keep methods small** and focused
7. **Write tests** for all public methods
8. **Use version control** and follow commit message standards
9. **Code review** all changes
10. **Refactor regularly** to maintain code quality

## Tools and Resources

- **IDE Plugins:** Code formatting, inspections
- **Build Tools:** Maven, Gradle with quality plugins
- **CI/CD:** Automated quality checks
- **Books:** "Clean Code" by Robert C. Martin
- **Online Resources:** Oracle Java Tutorials, Baeldung

This chapter provides the foundation for writing professional, maintainable Java code that follows industry standards and best practices.