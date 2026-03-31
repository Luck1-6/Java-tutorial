package Chapter26_SOLID_Principles;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * Chapter 26: SOLID Principles
 * SOLID is an acronym for five design principles intended to make software designs
 * more understandable, flexible, and maintainable.
 */

// ==================== SINGLE RESPONSIBILITY PRINCIPLE (SRP) ====================

/**
 * BAD EXAMPLE: Violates SRP - UserManager handles multiple responsibilities
 */
class BadUserManager {
    public void createUser(String username) {
        // Validate user
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("Invalid username");
        }

        // Save to database
        System.out.println("Saving user " + username + " to database");

        // Send email notification
        System.out.println("Sending welcome email to " + username);
    }

    public void deleteUser(String username) {
        // Validate user exists
        System.out.println("Checking if user " + username + " exists");

        // Delete from database
        System.out.println("Deleting user " + username + " from database");

        // Log the deletion
        System.out.println("Logging deletion of user " + username);
    }
}

/**
 * GOOD EXAMPLE: Follows SRP - Each class has single responsibility
 */
class UserValidator {
    public boolean isValidUsername(String username) {
        return username != null && !username.isEmpty() && username.length() >= 3;
    }
}

class EmailService {
    public void sendWelcomeEmail(String username) {
        System.out.println("Sending welcome email to " + username);
    }
}

class UserService {
    private UserValidator validator;
    private BadUserRepository repository;
    private EmailService emailService;

    public UserService() {
        this.validator = new UserValidator();
        this.repository = new BadUserRepository();
        this.emailService = new EmailService();
    }

    public void createUser(String username) {
        if (!validator.isValidUsername(username)) {
            throw new IllegalArgumentException("Invalid username");
        }

        User user = new User(username);
        repository.save(user);
        emailService.sendWelcomeEmail(username);
    }
}

class User {
    private String username;
    private String name;

    public User(String username) {
        this.username = username;
        this.name = username; // Default name to username
    }

    public User(String username, String name) {
        this.username = username;
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }
}

// ==================== OPEN-CLOSED PRINCIPLE (OCP) ====================

/**
 * BAD EXAMPLE: Violates OCP - Need to modify class for new shapes
 */
class BadAreaCalculator {
    public double calculateArea(Object shape) {
        if (shape instanceof Rectangle) {
            Rectangle rect = (Rectangle) shape;
            return rect.getWidth() * rect.getHeight();
        } else if (shape instanceof Circle) {
            Circle circle = (Circle) shape;
            return Math.PI * circle.getRadius() * circle.getRadius();
        }
        return 0;
    }
}

class Rectangle {
    private double width, height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() { return width; }
    public double getHeight() { return height; }
}

class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() { return radius; }
}

/**
 * GOOD EXAMPLE: Follows OCP - Extensible without modification
 */
interface Shape {
    double calculateArea();
}

class RectangleOCP implements Shape {
    private double width, height;

    public RectangleOCP(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }
}

class CircleOCP implements Shape {
    private double radius;

    public CircleOCP(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Triangle implements Shape {
    private double base, height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}

class AreaCalculator {
    public double calculateTotalArea(Shape[] shapes) {
        double total = 0;
        for (Shape shape : shapes) {
            total += shape.calculateArea();
        }
        return total;
    }
}

// ==================== LISKOV SUBSTITUTION PRINCIPLE (LSP) ====================

/**
 * BAD EXAMPLE: Violates LSP - Square cannot substitute Rectangle
 */
class BadRectangle {
    protected double width, height;

    public void setWidth(double width) { this.width = width; }
    public void setHeight(double height) { this.height = height; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public double getArea() { return width * height; }
}

class BadSquare extends BadRectangle {
    @Override
    public void setWidth(double width) {
        this.width = width;
        this.height = width; // Violates LSP - changes both dimensions
    }

    @Override
    public void setHeight(double height) {
        this.height = height;
        this.width = height; // Violates LSP - changes both dimensions
    }
}

/**
 * GOOD EXAMPLE: Follows LSP - Proper inheritance hierarchy
 */
interface Shape2D {
    double getArea();
}

class RectangleLSP implements Shape2D {
    protected double width, height;

    public RectangleLSP(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public void setWidth(double width) { this.width = width; }
    public void setHeight(double height) { this.height = height; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }

    @Override
    public double getArea() { return width * height; }
}

class Square implements Shape2D {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    public void setSide(double side) { this.side = side; }
    public double getSide() { return side; }

    @Override
    public double getArea() { return side * side; }
}

// ==================== INTERFACE SEGREGATION PRINCIPLE (ISP) ====================

/**
 * BAD EXAMPLE: Violates ISP - Fat interface with unrelated methods
 */
interface BadWorker {
    void work();
    void eat();
    void sleep();
    void code();
    void test();
    void deploy();
}

class HumanWorker implements BadWorker {
    @Override
    public void work() { System.out.println("Working"); }
    @Override
    public void eat() { System.out.println("Eating"); }
    @Override
    public void sleep() { System.out.println("Sleeping"); }
    @Override
    public void code() { System.out.println("Coding"); }
    @Override
    public void test() { System.out.println("Testing"); }
    @Override
    public void deploy() { System.out.println("Deploying"); }
}

class RobotWorker implements BadWorker {
    @Override
    public void work() { System.out.println("Working"); }
    @Override
    public void eat() { /* Robots don't eat */ }
    @Override
    public void sleep() { /* Robots don't sleep */ }
    @Override
    public void code() { System.out.println("Coding"); }
    @Override
    public void test() { System.out.println("Testing"); }
    @Override
    public void deploy() { System.out.println("Deploying"); }
}

/**
 * GOOD EXAMPLE: Follows ISP - Segregated interfaces
 */
interface Workable {
    void work();
}

interface Eatable {
    void eat();
}

interface Sleepable {
    void sleep();
}

interface Codeable {
    void code();
}

interface Testable {
    void test();
}

interface Deployable {
    void deploy();
}

class Human implements Workable, Eatable, Sleepable, Codeable, Testable, Deployable {
    @Override
    public void work() { System.out.println("Human working"); }
    @Override
    public void eat() { System.out.println("Human eating"); }
    @Override
    public void sleep() { System.out.println("Human sleeping"); }
    @Override
    public void code() { System.out.println("Human coding"); }
    @Override
    public void test() { System.out.println("Human testing"); }
    @Override
    public void deploy() { System.out.println("Human deploying"); }
}

class Robot implements Workable, Codeable, Testable, Deployable {
    @Override
    public void work() { System.out.println("Robot working"); }
    @Override
    public void code() { System.out.println("Robot coding"); }
    @Override
    public void test() { System.out.println("Robot testing"); }
    @Override
    public void deploy() { System.out.println("Robot deploying"); }
}

// ==================== DEPENDENCY INVERSION PRINCIPLE (DIP) ====================

/**
 * BAD EXAMPLE: Violates DIP - High-level module depends on low-level module
 */
class BadEmailService {
    public void sendEmail(String message) {
        System.out.println("Sending email: " + message);
    }
}

class BadNotificationService {
    private BadEmailService emailService;

    public BadNotificationService() {
        this.emailService = new BadEmailService(); // Direct dependency
    }

    public void sendNotification(String message) {
        emailService.sendEmail(message);
    }
}

/**
 * GOOD EXAMPLE: Follows DIP - Depends on abstraction
 */
interface MessageService {
    void sendMessage(String message);
}

class EmailServiceDIP implements MessageService {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending email: " + message);
    }
}

class SMSService implements MessageService {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

class NotificationService {
    private MessageService messageService;

    // Dependency injection through constructor
    public NotificationService(MessageService messageService) {
        this.messageService = messageService;
    }

    public void sendNotification(String message) {
        messageService.sendMessage(message);
        messageService.sendMessage(message);
    }
}

// ==================== ADDITIONAL SOLID EXAMPLES ====================

// ==================== SRP: E-COMMERCE SYSTEM ====================

/**
 * BAD EXAMPLE: OrderProcessor violates SRP
 */
class BadOrderProcessor {
    public void processOrder(Order order) {
        // Validate order
        if (order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must have items");
        }

        // Calculate total
        double total = order.getItems().stream()
                .mapToDouble(Item::getPrice)
                .sum();

        // Apply tax
        double tax = total * 0.08;
        total += tax;

        // Process payment
        System.out.println("Processing payment of $" + total);

        // Send confirmation email
        System.out.println("Sending confirmation email for order " + order.getId());

        // Update inventory
        for (Item item : order.getItems()) {
            System.out.println("Reducing inventory for " + item.getName());
        }

        // Log order
        System.out.println("Logging order " + order.getId());
    }
}

/**
 * GOOD EXAMPLE: Separated responsibilities
 */
class Order {
    private String id;
    private List<Item> items;
    private double total;

    public Order(String id, List<Item> items) {
        this.id = id;
        this.items = items;
    }

    public String getId() { return id; }
    public List<Item> getItems() { return items; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}

class Item {
    private String name;
    private double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
}

class OrderValidator {
    public void validate(Order order) {
        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Order must have items");
        }
        if (order.getId() == null || order.getId().trim().isEmpty()) {
            throw new IllegalArgumentException("Order must have valid ID");
        }
    }
}

class PriceCalculator {
    private static final double TAX_RATE = 0.08;

    public double calculateTotal(Order order) {
        double subtotal = order.getItems().stream()
                .mapToDouble(Item::getPrice)
                .sum();
        double tax = subtotal * TAX_RATE;
        return subtotal + tax;
    }
}

class PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Processing payment of $" + amount);
        // Simulate payment processing
    }
}

class EmailNotifier {
    public void sendOrderConfirmation(String orderId) {
        System.out.println("Sending confirmation email for order " + orderId);
    }
}

class InventoryManager {
    public void updateInventory(List<Item> items) {
        for (Item item : items) {
            System.out.println("Reducing inventory for " + item.getName());
        }
    }
}

class OrderLogger {
    public void logOrder(Order order) {
        System.out.println("Logging order " + order.getId() + " with total $" + order.getTotal());
    }
}

class OrderProcessorSRP {
    private OrderValidator validator;
    private PriceCalculator calculator;
    private PaymentProcessor paymentProcessor;
    private EmailNotifier emailNotifier;
    private InventoryManager inventoryManager;
    private OrderLogger logger;

    public OrderProcessorSRP() {
        this.validator = new OrderValidator();
        this.calculator = new PriceCalculator();
        this.paymentProcessor = new PaymentProcessor();
        this.emailNotifier = new EmailNotifier();
        this.inventoryManager = new InventoryManager();
        this.logger = new OrderLogger();
    }

    public void processOrder(Order order) {
        validator.validate(order);
        double total = calculator.calculateTotal(order);
        order.setTotal(total);
        paymentProcessor.processPayment(total);
        emailNotifier.sendOrderConfirmation(order.getId());
        inventoryManager.updateInventory(order.getItems());
        logger.logOrder(order);
    }
}

// ==================== OCP: SHAPE DRAWING SYSTEM ====================

/**
 * BAD EXAMPLE: DrawingApp violates OCP
 */
class BadDrawingApp {
    public void drawShape(String shapeType) {
        if (shapeType.equals("circle")) {
            System.out.println("Drawing a circle");
        } else if (shapeType.equals("square")) {
            System.out.println("Drawing a square");
        } else if (shapeType.equals("triangle")) {
            System.out.println("Drawing a triangle");
        }
        // Adding a new shape requires modifying this class
    }
}

/**
 * GOOD EXAMPLE: Extensible shape system
 */
interface Drawable {
    void draw();
    double getArea();
}

abstract class ShapeOCP implements Drawable {
    protected String color;

    public ShapeOCP(String color) {
        this.color = color;
    }

    public String getColor() { return color; }
}

class CircleOCPAdvanced extends ShapeOCP {
    private double radius;

    public CircleOCPAdvanced(double radius, String color) {
        super(color);
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " circle with radius " + radius);
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class SquareOCPAdvanced extends ShapeOCP {
    private double side;

    public SquareOCPAdvanced(double side, String color) {
        super(color);
        this.side = side;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " square with side " + side);
    }

    @Override
    public double getArea() {
        return side * side;
    }
}

class TriangleOCPAdvanced extends ShapeOCP {
    private double base, height;

    public TriangleOCPAdvanced(double base, double height, String color) {
        super(color);
        this.base = base;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " triangle with base " + base + " and height " + height);
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }
}

// New shape can be added without modifying existing code
class PentagonAdvanced extends ShapeOCP {
    private double side;

    public PentagonAdvanced(double side, String color) {
        super(color);
        this.side = side;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a " + color + " pentagon with side " + side);
    }

    @Override
    public double getArea() {
        // Simplified area calculation for pentagon
        return (5 * side * side) / (4 * Math.tan(Math.PI / 5));
    }
}

class DrawingApp {
    private List<Drawable> shapes = new ArrayList<>();

    public void addShape(Drawable shape) {
        shapes.add(shape);
    }

    public void drawAllShapes() {
        for (Drawable shape : shapes) {
            shape.draw();
        }
    }

    public double getTotalArea() {
        return shapes.stream().mapToDouble(Drawable::getArea).sum();
    }
}

// ==================== LSP: VEHICLE HIERARCHY ====================

/**
 * BAD EXAMPLE: Vehicle hierarchy violates LSP
 */
class BadVehicle {
    public void startEngine() {
        System.out.println("Starting engine");
    }

    public void accelerate() {
        System.out.println("Accelerating");
    }

    public void stop() {
        System.out.println("Stopping vehicle");
    }
}

class BadElectricCar extends BadVehicle {
    @Override
    public void startEngine() {
        throw new UnsupportedOperationException("Electric cars don't have engines!");
    }
}

/**
 * GOOD EXAMPLE: Proper vehicle hierarchy
 */
interface Vehicle {
    void accelerate();
    void stop();
    String getFuelType();
}

interface EnginePowered {
    void startEngine();
    void stopEngine();
}

interface ElectricPowered {
    void chargeBattery();
    double getBatteryLevel();
}

class GasolineCar implements Vehicle, EnginePowered {
    private boolean engineRunning = false;

    @Override
    public void startEngine() {
        engineRunning = true;
        System.out.println("Starting gasoline engine");
    }

    @Override
    public void stopEngine() {
        engineRunning = false;
        System.out.println("Stopping gasoline engine");
    }

    @Override
    public void accelerate() {
        if (!engineRunning) {
            throw new IllegalStateException("Engine must be running to accelerate");
        }
        System.out.println("Accelerating gasoline car");
    }

    @Override
    public void stop() {
        System.out.println("Stopping gasoline car");
    }

    @Override
    public String getFuelType() {
        return "Gasoline";
    }
}

class ElectricCar implements Vehicle, ElectricPowered {
    private double batteryLevel = 100.0;

    @Override
    public void chargeBattery() {
        batteryLevel = 100.0;
        System.out.println("Charging battery to 100%");
    }

    @Override
    public double getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void accelerate() {
        if (batteryLevel < 10) {
            throw new IllegalStateException("Battery too low to accelerate");
        }
        batteryLevel -= 5;
        System.out.println("Accelerating electric car, battery at " + batteryLevel + "%");
    }

    @Override
    public void stop() {
        System.out.println("Stopping electric car");
    }

    @Override
    public String getFuelType() {
        return "Electricity";
    }
}

class Bicycle implements Vehicle {
    @Override
    public void accelerate() {
        System.out.println("Pedaling faster");
    }

    @Override
    public void stop() {
        System.out.println("Applying brakes");
    }

    @Override
    public String getFuelType() {
        return "Human Power";
    }
}

class VehicleManager {
    public void testVehicles(List<Vehicle> vehicles) {
        for (Vehicle vehicle : vehicles) {
            System.out.println("Testing " + vehicle.getFuelType() + " vehicle:");
            try {
                if (vehicle instanceof GasolineCar) {
                    ((GasolineCar) vehicle).startEngine();
                }
                vehicle.accelerate();
                vehicle.stop();
                if (vehicle instanceof GasolineCar) {
                    ((GasolineCar) vehicle).stopEngine();
                }
            } catch (Exception e) {
                System.out.println("Error testing vehicle: " + e.getMessage());
            }
            System.out.println();
        }
    }
}

// ==================== ISP: WORKER SYSTEM ====================

/**
 * BAD EXAMPLE: Worker interface violates ISP
 */
interface BadWorkerInterface {
    void work();
    void eat();
    void sleep();
    void code();
    void test();
    void design();
    void manage();
    void clean();
}

/**
 * GOOD EXAMPLE: Segregated interfaces
 */
interface WorkableISP {
    void work();
}

interface EatableISP {
    void eat();
}

interface SleepableISP {
    void sleep();
}

interface CodeableISP {
    void code();
}

interface TestableISP {
    void test();
}

interface DesignableISP {
    void design();
}

interface ManageableISP {
    void manage();
}

interface Cleanable {
    void clean();
}

// Robot implementations
class BasicRobot implements WorkableISP {
    @Override
    public void work() {
        System.out.println("Robot performing basic work");
    }
}

class CodingRobot implements WorkableISP, CodeableISP {
    @Override
    public void work() {
        System.out.println("Robot performing coding work");
    }

    @Override
    public void code() {
        System.out.println("Robot writing code");
    }
}

class CleaningRobot implements WorkableISP, Cleanable {
    @Override
    public void work() {
        System.out.println("Robot performing cleaning work");
    }

    @Override
    public void clean() {
        System.out.println("Robot cleaning workspace");
    }
}

// Human implementations
class Developer implements WorkableISP, EatableISP, SleepableISP, CodeableISP, TestableISP {
    @Override
    public void work() { System.out.println("Developer working"); }
    @Override
    public void eat() { System.out.println("Developer eating"); }
    @Override
    public void sleep() { System.out.println("Developer sleeping"); }
    @Override
    public void code() { System.out.println("Developer coding"); }
    @Override
    public void test() { System.out.println("Developer testing"); }
}

class Manager implements WorkableISP, EatableISP, SleepableISP, ManageableISP, DesignableISP {
    @Override
    public void work() { System.out.println("Manager working"); }
    @Override
    public void eat() { System.out.println("Manager eating"); }
    @Override
    public void sleep() { System.out.println("Manager sleeping"); }
    @Override
    public void manage() { System.out.println("Manager managing team"); }
    @Override
    public void design() { System.out.println("Manager designing architecture"); }
}

class Janitor implements WorkableISP, EatableISP, SleepableISP, Cleanable {
    @Override
    public void work() { System.out.println("Janitor working"); }
    @Override
    public void eat() { System.out.println("Janitor eating"); }
    @Override
    public void sleep() { System.out.println("Janitor sleeping"); }
    @Override
    public void clean() { System.out.println("Janitor cleaning"); }
}

// ==================== DIP: DATABASE SYSTEM ====================

/**
 * BAD EXAMPLE: High-level module depends on low-level module
 */
class BadUserRepository {
    public void save(User user) {
        // Direct database implementation
        System.out.println("Saving user to MySQL database: " + user.getName());
    }

    public User findUser(String id) {
        // Direct database implementation
        System.out.println("Finding user in MySQL database: " + id);
        return new User(id, "User from MySQL");
    }
}

class BadUserService {
    private BadUserRepository repository;

    public BadUserService() {
        this.repository = new BadUserRepository(); // Tight coupling
    }

    public void createUser(String name) {
        User user = new User(java.util.UUID.randomUUID().toString(), name);
        repository.save(user);
    }
}

/**
 * GOOD EXAMPLE: Both depend on abstractions
 */
interface UserRepository {
    void save(User user);
    User findById(String id);
    List<User> findAll();
}

interface UserNotificationService {
    void notifyUserCreated(User user);
    void notifyUserUpdated(User user);
}

// Concrete implementations
class MySQLUserRepository implements UserRepository {
    @Override
    public void save(User user) {
        System.out.println("Saving user to MySQL: " + user.getName());
    }

    @Override
    public User findById(String id) {
        System.out.println("Finding user in MySQL: " + id);
        return new User(id, "User from MySQL");
    }

    @Override
    public List<User> findAll() {
        System.out.println("Finding all users in MySQL");
        return Arrays.asList(new User("1", "User 1"), new User("2", "User 2"));
    }
}

class PostgreSQLUserRepository implements UserRepository {
    @Override
    public void save(User user) {
        System.out.println("Saving user to PostgreSQL: " + user.getName());
    }

    @Override
    public User findById(String id) {
        System.out.println("Finding user in PostgreSQL: " + id);
        return new User(id, "User from PostgreSQL");
    }

    @Override
    public List<User> findAll() {
        System.out.println("Finding all users in PostgreSQL");
        return Arrays.asList(new User("1", "User 1"), new User("2", "User 2"));
    }
}

class EmailNotificationService implements UserNotificationService {
    @Override
    public void notifyUserCreated(User user) {
        System.out.println("Sending email notification for user creation: " + user.getName());
    }

    @Override
    public void notifyUserUpdated(User user) {
        System.out.println("Sending email notification for user update: " + user.getName());
    }
}

class SMSNotificationService implements UserNotificationService {
    @Override
    public void notifyUserCreated(User user) {
        System.out.println("Sending SMS notification for user creation: " + user.getName());
    }

    @Override
    public void notifyUserUpdated(User user) {
        System.out.println("Sending SMS notification for user update: " + user.getName());
    }
}

// High-level module
class UserServiceDIP {
    private UserRepository userRepository;
    private UserNotificationService notificationService;

    // Constructor injection
    public UserServiceDIP(UserRepository userRepository, UserNotificationService notificationService) {
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }

    public void createUser(String name) {
        User user = new User(java.util.UUID.randomUUID().toString(), name);
        userRepository.save(user);
        notificationService.notifyUserCreated(user);
    }

    public void updateUser(User user) {
        userRepository.save(user);
        notificationService.notifyUserUpdated(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}

public class SOLIDPrinciples {

    // ==================== ADDITIONAL SOLID EXAMPLES ====================

    public static void demonstrateSRP_Ecommerce() {
        System.out.println("\n=== SRP: E-commerce Order Processing ===");

        // Create order
        List<Item> items = Arrays.asList(
            new Item("Laptop", 999.99),
            new Item("Mouse", 29.99)
        );
        Order order = new Order("ORD-001", items);

        // Process order using SRP-compliant processor
        OrderProcessorSRP processor = new OrderProcessorSRP();
        processor.processOrder(order);
    }

    public static void demonstrateOCP_Shapes() {
        System.out.println("\n=== OCP: Shape Drawing System ===");

        DrawingApp app = new DrawingApp();

        // Add different shapes
        app.addShape(new CircleOCPAdvanced(5.0, "red"));
        app.addShape(new SquareOCPAdvanced(4.0, "blue"));
        app.addShape(new TriangleOCPAdvanced(6.0, 3.0, "green"));
        app.addShape(new PentagonAdvanced(3.0, "yellow")); // New shape added without modifying existing code

        app.drawAllShapes();
        System.out.println("Total area: " + app.getTotalArea());
    }

    public static void demonstrateLSP_Vehicles() {
        System.out.println("\n=== LSP: Vehicle Hierarchy ===");

        List<Vehicle> vehicles = Arrays.asList(
            new GasolineCar(),
            new ElectricCar(),
            new Bicycle()
        );

        VehicleManager manager = new VehicleManager();

        // All vehicles can be used interchangeably
        manager.testVehicles(vehicles);

        // Demonstrate specific capabilities
        GasolineCar gasCar = new GasolineCar();
        gasCar.startEngine();
        gasCar.accelerate();
        gasCar.stopEngine();

        ElectricCar electricCar = new ElectricCar();
        electricCar.chargeBattery();
        System.out.println("Battery level: " + electricCar.getBatteryLevel() + "%");
        electricCar.accelerate();
        System.out.println("Battery level after acceleration: " + electricCar.getBatteryLevel() + "%");
    }

    public static void demonstrateISP_Workers() {
        System.out.println("\n=== ISP: Worker System ===");

        List<WorkableISP> workers = Arrays.asList(
            new BasicRobot(),
            new CodingRobot(),
            new CleaningRobot(),
            new Developer(),
            new Manager(),
            new Janitor()
        );

        for (WorkableISP worker : workers) {
            worker.work();

            // Demonstrate specific capabilities
            if (worker instanceof Codeable) {
                ((Codeable) worker).code();
            }
            if (worker instanceof Cleanable) {
                ((Cleanable) worker).clean();
            }
            if (worker instanceof ManageableISP) {
                ((ManageableISP) worker).manage();
            }
        }
    }

    public static void demonstrateDIP_Database() {
        System.out.println("\n=== DIP: Database System ===");

        // Use MySQL repository with email notifications
        UserRepository mysqlRepo = new MySQLUserRepository();
        UserNotificationService emailService = new EmailNotificationService();
        UserServiceDIP userService = new UserServiceDIP(mysqlRepo, emailService);

        userService.createUser("John Doe");
        List<User> users = userService.getAllUsers();
        System.out.println("Found " + users.size() + " users");

        // Switch to PostgreSQL repository with SMS notifications
        UserRepository postgresRepo = new PostgreSQLUserRepository();
        UserNotificationService smsService = new SMSNotificationService();
        UserServiceDIP userService2 = new UserServiceDIP(postgresRepo, smsService);

        userService2.createUser("Jane Smith");
    }

    // ==================== MAIN METHOD WITH ALL DEMONSTRATIONS ====================

    public static void main(String[] args) {
        System.out.println("=== SOLID Principles Comprehensive Demonstration ===\n");

        // Original demonstrations
        demonstrateBasicSOLID();

        // Additional comprehensive examples
        demonstrateSRP_Ecommerce();
        demonstrateOCP_Shapes();
        demonstrateLSP_Vehicles();
        demonstrateISP_Workers();
        demonstrateDIP_Database();

        System.out.println("\n=== All SOLID Principle Demonstrations Completed ===");
    }

    public static void demonstrateBasicSOLID() {
        System.out.println("\n=== Basic SOLID Principles Demonstration ===");

        // Basic SRP Example
        System.out.println("\n1. Single Responsibility Principle (SRP):");
        UserService userService = new UserService();
        userService.createUser("john_doe");

        // Basic OCP Example
        System.out.println("\n2. Open/Closed Principle (OCP):");
        Shape[] shapes = {
            new RectangleOCP(5, 10),
            new CircleOCP(7),
            new Triangle(6, 8)
        };
        AreaCalculator calculator = new AreaCalculator();
        System.out.println("Total area: " + calculator.calculateTotalArea(shapes));

        // Basic LSP Example
        System.out.println("\n3. Liskov Substitution Principle (LSP):");
        Shape2D rectangle = new RectangleLSP(4, 5);
        Shape2D square = new Square(4);
        System.out.println("Rectangle area: " + rectangle.getArea());
        System.out.println("Square area: " + square.getArea());

        // Basic ISP Example
        System.out.println("\n4. Interface Segregation Principle (ISP):");
        Human human = new Human();
        Robot robot = new Robot();
        System.out.print("Human: ");
        human.work();
        human.code();
        System.out.print("Robot: ");
        robot.work();
        robot.code();

        // Basic DIP Example
        System.out.println("\n5. Dependency Inversion Principle (DIP):");
        MessageService emailService = new EmailServiceDIP();
        MessageService smsService = new SMSService();
        NotificationService emailNotifier = new NotificationService(emailService);
        NotificationService smsNotifier = new NotificationService(smsService);
        emailNotifier.sendNotification("Hello via Email!");
        smsNotifier.sendNotification("Hello via SMS!");

        System.out.println("\n=== Basic SOLID Demonstration Completed ===");
    }
}