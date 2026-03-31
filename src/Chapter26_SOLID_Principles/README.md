# Chapter 26: SOLID Principles

This chapter covers the SOLID principles, which are fundamental guidelines for object-oriented design that help create maintainable, extensible, and testable software.

## SOLID Principles Overview

SOLID is an acronym representing five fundamental principles of object-oriented programming and design:

1. **S** - Single Responsibility Principle (SRP)
2. **O** - Open-Closed Principle (OCP)
3. **L** - Liskov Substitution Principle (LSP)
4. **I** - Interface Segregation Principle (ISP)
5. **D** - Dependency Inversion Principle (DIP)

## Files Overview

### 1. SOLIDPrinciples.java
**Principles Covered:**
- Single Responsibility Principle (SRP)
- Open-Closed Principle (OCP)
- Liskov Substitution Principle (LSP)
- Interface Segregation Principle (ISP)
- Dependency Inversion Principle (DIP)

**Key Concepts:**
- Good vs Bad examples for each principle
- Practical implementations
- Design pattern foundations
- Real-world scenarios (E-commerce, Vehicles, Workers, Database systems)

## Comprehensive Examples

### SRP: E-commerce Order Processing
- **Bad Example:** Single class handling validation, calculation, payment, email, inventory, logging
- **Good Example:** Separated into OrderValidator, PriceCalculator, PaymentProcessor, EmailNotifier, InventoryManager, OrderLogger
- **Benefits:** Easier testing, maintenance, and modification

### OCP: Shape Drawing System
- **Bad Example:** DrawingApp with conditional logic for each shape type
- **Good Example:** Extensible Drawable interface with ShapeOCP abstract class
- **Benefits:** New shapes (Pentagon) added without modifying existing code

### LSP: Vehicle Hierarchy
- **Bad Example:** ElectricCar throws exception for startEngine()
- **Good Example:** Proper interface segregation (Vehicle, EnginePowered, ElectricPowered)
- **Benefits:** All vehicles can be used interchangeably through Vehicle interface

### ISP: Worker System
- **Bad Example:** Single Worker interface with unrelated methods
- **Good Example:** Segregated interfaces (Workable, Eatable, Codeable, etc.)
- **Benefits:** Classes implement only relevant interfaces

### DIP: Database System
- **Bad Example:** UserService directly depends on MySQLUserRepository
- **Good Example:** Both depend on UserRepository and UserNotificationService abstractions
- **Benefits:** Easy to switch databases or notification methods

## Principle Details

### 1. Single Responsibility Principle (SRP)
**Definition:** A class should have only one reason to change, meaning it should have only one job.

**Benefits:**
- Easier testing and maintenance
- Clear separation of concerns
- Improved readability

**Example:** User management separated into UserService, UserRepository, EmailService

### 2. Open-Closed Principle (OCP)
**Definition:** Software entities should be open for extension but closed for modification.

**Benefits:**
- Extensibility without breaking existing code
- Reduced coupling
- Easier to add new features

**Example:** Shape hierarchy using interfaces for extensibility

### 3. Liskov Substitution Principle (LSP)
**Definition:** Objects of a superclass should be replaceable with objects of its subclasses without affecting the correctness of the program.

**Benefits:**
- Proper inheritance hierarchies
- Behavioral consistency
- Reliable polymorphism

**Example:** Rectangle vs Square - proper abstraction using interfaces

### 4. Interface Segregation Principle (ISP)
**Definition:** Clients should not be forced to depend on interfaces they don't use.

**Benefits:**
- Smaller, focused interfaces
- Reduced coupling
- More flexible designs

**Example:** Separate interfaces for Workable, Eatable, Codeable, etc.

### 5. Dependency Inversion Principle (DIP)
**Definition:** High-level modules should not depend on low-level modules. Both should depend on abstractions.

**Benefits:**
- Loose coupling
- Testability
- Flexibility in implementation

**Example:** NotificationService depends on MessageService interface, not concrete implementations

## Running the Examples

```bash
javac Chapter26_SOLID_Principles/SOLIDPrinciples.java
java -cp . Chapter26_SOLID_Principles.SOLIDPrinciples
```

## Common Violations and Fixes

### SRP Violations:
- God classes with multiple responsibilities
- Methods doing too many things
- Classes handling UI, business logic, and data access

### OCP Violations:
- Switch statements for type checking
- Conditional logic for different subtypes
- Modification of existing code for new features

### LSP Violations:
- Incorrect inheritance hierarchies
- Method overriding that changes expected behavior
- Subclasses that don't honor parent contracts

### ISP Violations:
- Fat interfaces with unrelated methods
- Classes implementing methods they don't need
- Forced dependencies on unused functionality

### DIP Violations:
- Direct instantiation of dependencies
- Tight coupling between modules
- High-level modules depending on low-level details

## Benefits of SOLID Principles

1. **Maintainability:** Easier to modify and extend code
2. **Testability:** Better unit testing capabilities
3. **Reusability:** Components can be reused in different contexts
4. **Flexibility:** Changes have minimal impact on other parts
5. **Readability:** Clear structure and responsibilities

## Design Patterns and SOLID

SOLID principles form the foundation for many design patterns:
- **Factory Pattern** uses DIP
- **Strategy Pattern** uses OCP and DIP
- **Decorator Pattern** uses OCP and LSP
- **Observer Pattern** uses DIP and ISP

## Best Practices

1. **Start with SRP:** Ensure each class has a single responsibility
2. **Use interfaces:** Define contracts, not concrete implementations
3. **Favor composition over inheritance:** When appropriate
4. **Write tests first:** TDD helps identify design issues
5. **Refactor regularly:** Continuously improve design
6. **Code reviews:** Get feedback on design decisions

## Next Steps

- Chapter 27: Design Patterns
- Chapter 28: Java Coding Standards