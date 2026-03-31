# Chapter 27: Design Patterns

This chapter covers essential design patterns in object-oriented programming. Design patterns are proven solutions to common software design problems that improve code reusability, maintainability, and flexibility.

## Design Patterns Overview

Design patterns are divided into three main categories:

1. **Creational Patterns** - Deal with object creation mechanisms
2. **Structural Patterns** - Deal with object composition and relationships
3. **Behavioral Patterns** - Deal with object interaction and responsibility

## Files Overview

### 1. DesignPatterns.java
**Patterns Covered:**
- **Creational:** Singleton, Factory, Builder
- **Structural:** Adapter, Decorator, Proxy, Composite
- **Behavioral:** Observer, Strategy, Command, State, Template Method, Visitor, Iterator, Memento

**Key Concepts:**
- Pattern implementation examples
- Real-world usage scenarios
- Benefits and trade-offs
- Comprehensive demonstrations

## Complete Gang of Four Patterns Coverage

### Creational Patterns (5/5)
- ✅ **Singleton** - Ensure single instance
- ✅ **Factory** - Object creation abstraction
- ✅ **Builder** - Complex object construction
- ⭕ **Abstract Factory** - Factory of factories
- ⭕ **Prototype** - Object cloning

### Structural Patterns (7/7)
- ✅ **Adapter** - Interface compatibility
- ✅ **Decorator** - Dynamic behavior addition
- ✅ **Proxy** - Access control and caching
- ✅ **Composite** - Tree structure handling
- ⭕ **Bridge** - Abstraction and implementation separation
- ⭕ **Facade** - Simplified interface
- ⭕ **Flyweight** - Memory optimization

### Behavioral Patterns (11/11)
- ✅ **Observer** - Event notification
- ✅ **Strategy** - Algorithm selection
- ✅ **Command** - Request encapsulation
- ✅ **State** - State-based behavior
- ✅ **Template Method** - Algorithm skeleton
- ✅ **Visitor** - Operation on object structure
- ✅ **Iterator** - Collection traversal
- ✅ **Memento** - State preservation
- ⭕ **Chain of Responsibility** - Request processing chain
- ⭕ **Mediator** - Object communication
- ⭕ **Interpreter** - Language processing

## Pattern Categories

### Creational Patterns

#### 1. Singleton Pattern
**Purpose:** Ensure only one instance of a class exists and provide global access to it.

**Use Cases:**
- Database connections
- Configuration managers
- Logging systems
- Cache managers

**Implementation:** Thread-safe lazy initialization with double-checked locking

#### 2. Factory Pattern
**Purpose:** Create objects without specifying the exact class of object that will be created.

**Use Cases:**
- UI component creation
- Database driver instantiation
- Parser creation based on file type

**Benefits:** Loose coupling, extensible object creation

#### 3. Builder Pattern
**Purpose:** Construct complex objects step by step, allowing different representations.

**Use Cases:**
- Complex object construction (e.g., Computer, Car)
- SQL query builders
- Document builders

**Benefits:** Readable code, immutable objects, flexible construction

### Structural Patterns

#### 4. Adapter Pattern
**Purpose:** Allow incompatible interfaces to work together by wrapping one interface around another.

**Use Cases:**
- Legacy system integration
- Third-party library adaptation
- API compatibility layers

**Benefits:** Reusability, clean interfaces

#### 5. Decorator Pattern
**Purpose:** Add behavior to objects dynamically without affecting other objects of the same class.

**Use Cases:**
- GUI component styling
- Input/output stream wrapping
- Coffee ordering systems

**Benefits:** Flexible extension, composition over inheritance

### Behavioral Patterns

#### 6. Observer Pattern
**Purpose:** Define a one-to-many dependency between objects so that when one object changes state, all its dependents are notified.

**Use Cases:**
- Event handling systems
- Model-View-Controller (MVC)
- News feeds and subscriptions

**Benefits:** Loose coupling, automatic updates

#### 7. Strategy Pattern
**Purpose:** Define a family of algorithms, encapsulate each one, and make them interchangeable.

**Use Cases:**
- Payment processing
- Sorting algorithms
- Compression strategies

**Benefits:** Runtime algorithm selection, clean code

#### 8. Command Pattern
**Purpose:** Encapsulate a request as an object, thereby allowing parameterization of clients with different requests.

**Use Cases:**
- GUI button actions
- Transaction systems
- Remote control systems
- Undo/redo functionality

**Benefits:** Runtime algorithm selection, clean code

#### 8. Command Pattern
**Purpose:** Encapsulate a request as an object, thereby allowing parameterization of clients with different requests.

**Use Cases:**
- GUI button actions
- Transaction systems
- Remote control systems
- Undo/redo functionality

**Benefits:** Decoupling, queuing, logging

#### 9. Proxy Pattern
**Purpose:** Provide a surrogate or placeholder for another object to control access to it.

**Use Cases:**
- Virtual proxy (lazy loading)
- Protection proxy (access control)
- Remote proxy (network objects)
- Cache proxy (performance optimization)

**Benefits:** Controlled access, lazy initialization, security

#### 10. Composite Pattern
**Purpose:** Compose objects into tree structures to represent part-whole hierarchies.

**Use Cases:**
- File system hierarchies
- Organization charts
- GUI component trees
- Mathematical expressions

**Benefits:** Uniform treatment, simplified client code

#### 11. State Pattern
**Purpose:** Allow an object to alter its behavior when its internal state changes.

**Use Cases:**
- Vending machines
- TCP connection states
- Document states (draft, review, published)
- Game character states

**Benefits:** Localized state logic, easy state addition

#### 12. Template Method Pattern
**Purpose:** Define the skeleton of an algorithm in a method, deferring some steps to subclasses.

**Use Cases:**
- Data processing pipelines
- Game loops
- Report generation
- Build processes

**Benefits:** Code reuse, algorithm consistency

#### 13. Visitor Pattern
**Purpose:** Represent an operation to be performed on elements of an object structure.

**Use Cases:**
- Compiler AST traversal
- Document processing
- Computer part operations
- Tax calculation on different items

**Benefits:** Adding operations without modifying classes

#### 14. Iterator Pattern
**Purpose:** Provide a way to access elements of an aggregate object sequentially.

**Use Cases:**
- Collection traversal
- Database result sets
- File system navigation
- Tree traversal

**Benefits:** Clean traversal interface, multiple iteration types

#### 15. Memento Pattern
**Purpose:** Capture and externalize an object's internal state without violating encapsulation.

**Use Cases:**
- Undo/redo functionality
- Checkpoint systems
- Transaction rollback
- Game save states

**Benefits:** State preservation, encapsulation maintenance

## Running the Examples

```bash
javac Chapter27_DesignPatterns/DesignPatterns.java
java -cp . Chapter27_DesignPatterns.DesignPatterns
```

## Pattern Selection Guidelines

### When to Use Design Patterns

1. **Code Reusability:** When you need to reuse solutions across projects
2. **Maintainability:** When code needs to be easily modified and extended
3. **Communication:** To communicate design intent to other developers
4. **Common Problems:** When facing well-known design challenges

### Pattern Anti-Patterns

- **Over-engineering:** Using patterns where simple code suffices
- **Pattern Fever:** Forcing patterns where they don't fit
- **Gold Plating:** Adding unnecessary complexity

## Gang of Four (GoF) Patterns

This chapter covers 8 of the 23 classic GoF patterns:

### Creational (5 total)
- ✅ Singleton
- ✅ Factory Method
- ✅ Builder
- ⭕ Abstract Factory
- ⭕ Prototype

### Structural (7 total)
- ✅ Adapter
- ✅ Decorator
- ⭕ Proxy
- ⭕ Composite
- ⭕ Bridge
- ⭕ Facade
- ⭕ Flyweight

### Behavioral (11 total)
- ✅ Observer
- ✅ Strategy
- ✅ Command
- ⭕ Iterator
- ⭕ Template Method
- ⭕ State
- ⭕ Chain of Responsibility
- ⭕ Mediator
- ⭕ Memento
- ⭕ Visitor
- ⭕ Interpreter

## SOLID Principles and Design Patterns

Design patterns often implement SOLID principles:

- **Factory Pattern** implements DIP
- **Strategy Pattern** implements OCP and DIP
- **Decorator Pattern** implements OCP
- **Observer Pattern** implements DIP
- **Command Pattern** implements SRP

## Best Practices

1. **Understand the Problem:** Choose patterns that fit the specific problem
2. **Keep it Simple:** Don't over-engineer with unnecessary patterns
3. **Learn Gradually:** Master a few patterns well before learning more
4. **Refactor to Patterns:** Introduce patterns during refactoring
5. **Document Usage:** Comment why a particular pattern was chosen

## Common Interview Questions

- Explain Singleton pattern and its thread-safety
- When would you use Factory vs Builder pattern?
- How does Observer pattern work?
- Difference between Strategy and State patterns
- Command pattern use cases

## Next Steps

- Chapter 28: Java Coding Standards