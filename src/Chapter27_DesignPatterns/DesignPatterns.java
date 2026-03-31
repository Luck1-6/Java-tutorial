package Chapter27_DesignPatterns;

import java.util.*;
import java.util.concurrent.*;

/**
 * Chapter 27: Design Patterns
 * Design patterns are proven solutions to common software design problems.
 * They provide reusable templates for solving recurring design issues.
 */

// ==================== CREATIONAL PATTERNS ====================

// 1. Singleton Pattern
class Singleton {
    private static volatile Singleton instance;
    private String data;

    private Singleton() {
        this.data = "Singleton Data";
    }

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}

// 2. Factory Pattern
interface Shape {
    void draw();
}

class Circle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Square implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Square");
    }
}

class Rectangle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

class ShapeFactory {
    public Shape createShape(String type) {
        switch (type.toLowerCase()) {
            case "circle":
                return new Circle();
            case "square":
                return new Square();
            case "rectangle":
                return new Rectangle();
            default:
                throw new IllegalArgumentException("Unknown shape type: " + type);
        }
    }
}

// 3. Builder Pattern
class Computer {
    private String cpu;
    private String ram;
    private String storage;
    private String graphicsCard;
    private boolean hasWifi;
    private boolean hasBluetooth;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
        this.hasWifi = builder.hasWifi;
        this.hasBluetooth = builder.hasBluetooth;
    }

    public static class Builder {
        private String cpu;
        private String ram;
        private String storage;
        private String graphicsCard;
        private boolean hasWifi = false;
        private boolean hasBluetooth = false;

        public Builder cpu(String cpu) {
            this.cpu = cpu;
            return this;
        }

        public Builder ram(String ram) {
            this.ram = ram;
            return this;
        }

        public Builder storage(String storage) {
            this.storage = storage;
            return this;
        }

        public Builder graphicsCard(String graphicsCard) {
            this.graphicsCard = graphicsCard;
            return this;
        }

        public Builder wifi(boolean hasWifi) {
            this.hasWifi = hasWifi;
            return this;
        }

        public Builder bluetooth(boolean hasBluetooth) {
            this.hasBluetooth = hasBluetooth;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }

    @Override
    public String toString() {
        return "Computer{" +
                "cpu='" + cpu + '\'' +
                ", ram='" + ram + '\'' +
                ", storage='" + storage + '\'' +
                ", graphicsCard='" + graphicsCard + '\'' +
                ", hasWifi=" + hasWifi +
                ", hasBluetooth=" + hasBluetooth +
                '}';
    }
}

// ==================== STRUCTURAL PATTERNS ====================

// 4. Adapter Pattern
interface MediaPlayer {
    void play(String audioType, String fileName);
}

interface AdvancedMediaPlayer {
    void playVlc(String fileName);
    void playMp4(String fileName);
}

class VlcPlayer implements AdvancedMediaPlayer {
    @Override
    public void playVlc(String fileName) {
        System.out.println("Playing vlc file: " + fileName);
    }

    @Override
    public void playMp4(String fileName) {
        // Do nothing
    }
}

class Mp4Player implements AdvancedMediaPlayer {
    @Override
    public void playVlc(String fileName) {
        // Do nothing
    }

    @Override
    public void playMp4(String fileName) {
        System.out.println("Playing mp4 file: " + fileName);
    }
}

class MediaAdapter implements MediaPlayer {
    AdvancedMediaPlayer advancedMusicPlayer;

    public MediaAdapter(String audioType) {
        if (audioType.equalsIgnoreCase("vlc")) {
            advancedMusicPlayer = new VlcPlayer();
        } else if (audioType.equalsIgnoreCase("mp4")) {
            advancedMusicPlayer = new Mp4Player();
        }
    }

    @Override
    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase("vlc")) {
            advancedMusicPlayer.playVlc(fileName);
        } else if (audioType.equalsIgnoreCase("mp4")) {
            advancedMusicPlayer.playMp4(fileName);
        }
    }
}

class AudioPlayer implements MediaPlayer {
    MediaAdapter mediaAdapter;

    @Override
    public void play(String audioType, String fileName) {
        if (audioType.equalsIgnoreCase("mp3")) {
            System.out.println("Playing mp3 file: " + fileName);
        } else if (audioType.equalsIgnoreCase("vlc") || audioType.equalsIgnoreCase("mp4")) {
            mediaAdapter = new MediaAdapter(audioType);
            mediaAdapter.play(audioType, fileName);
        } else {
            System.out.println("Invalid media. " + audioType + " format not supported");
        }
    }
}

// 5. Decorator Pattern
interface Coffee {
    double getCost();
    String getDescription();
}

class SimpleCoffee implements Coffee {
    @Override
    public double getCost() {
        return 2.0;
    }

    @Override
    public String getDescription() {
        return "Simple coffee";
    }
}

abstract class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost();
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription();
    }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.5;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", milk";
    }
}

class WhipDecorator extends CoffeeDecorator {
    public WhipDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.7;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", whip";
    }
}

class VanillaDecorator extends CoffeeDecorator {
    public VanillaDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public double getCost() {
        return super.getCost() + 0.6;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", vanilla";
    }
}

// ==================== BEHAVIORAL PATTERNS ====================

// 6. Observer Pattern
interface Observer {
    void update(String message);
}

interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers();
}

class NewsAgency implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String news;

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(news);
        }
    }

    public void setNews(String news) {
        this.news = news;
        notifyObservers();
    }
}

class NewsChannel implements Observer {
    private String name;

    public NewsChannel(String name) {
        this.name = name;
    }

    @Override
    public void update(String news) {
        System.out.println(name + " received news: " + news);
    }
}

// 7. Strategy Pattern
interface PaymentStrategy {
    void pay(int amount);
}

class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using credit card " + cardNumber);
    }
}

class PayPalPayment implements PaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using PayPal account " + email);
    }
}

class ShoppingCart {
    private List<Item> items = new ArrayList<>();
    private PaymentStrategy paymentStrategy;

    public void addItem(Item item) {
        items.add(item);
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void checkout() {
        int total = items.stream().mapToInt(Item::getPrice).sum();
        paymentStrategy.pay(total);
    }
}

class Item {
    private String name;
    private int price;

    public Item(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}

// 8. Command Pattern
interface Command {
    void execute();
    void undo();
}

class Light {
    public void turnOn() {
        System.out.println("Light is ON");
    }

    public void turnOff() {
        System.out.println("Light is OFF");
    }
}

class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOn();
    }

    @Override
    public void undo() {
        light.turnOff();
    }
}

class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOff();
    }

    @Override
    public void undo() {
        light.turnOn();
    }
}

class RemoteControl {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
    }

    public void pressUndo() {
        command.undo();
    }
}

// ==================== ADDITIONAL DESIGN PATTERNS ====================

// 9. Proxy Pattern
interface Image {
    void display();
}

class RealImage implements Image {
    private String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }

    private void loadFromDisk() {
        System.out.println("Loading image from disk: " + filename);
    }

    @Override
    public void display() {
        System.out.println("Displaying image: " + filename);
    }
}

class ProxyImage implements Image {
    private RealImage realImage;
    private String filename;

    public ProxyImage(String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }
        realImage.display();
    }
}

// 10. Composite Pattern
interface Employee {
    void showDetails();
    double getSalary();
    void addSubordinate(Employee employee);
    void removeSubordinate(Employee employee);
    List<Employee> getSubordinates();
}

class Developer implements Employee {
    private String name;
    private double salary;

    public Developer(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public void showDetails() {
        System.out.println("Developer: " + name + ", Salary: $" + salary);
    }

    @Override
    public double getSalary() {
        return salary;
    }

    @Override
    public void addSubordinate(Employee employee) {
        // Leaf node - no subordinates
    }

    @Override
    public void removeSubordinate(Employee employee) {
        // Leaf node - no subordinates
    }

    @Override
    public List<Employee> getSubordinates() {
        return new ArrayList<>();
    }
}

class Manager implements Employee {
    private String name;
    private double salary;
    private List<Employee> subordinates;

    public Manager(String name, double salary) {
        this.name = name;
        this.salary = salary;
        this.subordinates = new ArrayList<>();
    }

    @Override
    public void showDetails() {
        System.out.println("Manager: " + name + ", Salary: $" + salary);
        System.out.println("Subordinates:");
        for (Employee emp : subordinates) {
            System.out.print("  ");
            emp.showDetails();
        }
    }

    @Override
    public double getSalary() {
        double totalSalary = salary;
        for (Employee emp : subordinates) {
            totalSalary += emp.getSalary();
        }
        return totalSalary;
    }

    @Override
    public void addSubordinate(Employee employee) {
        subordinates.add(employee);
    }

    @Override
    public void removeSubordinate(Employee employee) {
        subordinates.remove(employee);
    }

    @Override
    public List<Employee> getSubordinates() {
        return new ArrayList<>(subordinates);
    }
}

// 11. State Pattern
interface VendingMachineState {
    void insertCoin(VendingMachine machine);
    void selectItem(VendingMachine machine);
    void dispenseItem(VendingMachine machine);
}

class VendingMachine {
    private VendingMachineState currentState;
    private int coins = 0;
    private boolean itemSelected = false;

    public VendingMachine() {
        currentState = new NoCoinState();
    }

    public void setState(VendingMachineState state) {
        this.currentState = state;
    }

    public void insertCoin() {
        currentState.insertCoin(this);
    }

    public void selectItem() {
        currentState.selectItem(this);
    }

    public void dispenseItem() {
        currentState.dispenseItem(this);
    }

    public void addCoin() {
        coins++;
        System.out.println("Coin inserted. Total coins: " + coins);
    }

    public void selectItemInternal() {
        itemSelected = true;
        System.out.println("Item selected");
    }

    public void dispenseItemInternal() {
        if (coins > 0 && itemSelected) {
            coins--;
            itemSelected = false;
            System.out.println("Item dispensed");
        }
    }

    public int getCoins() { return coins; }
    public boolean isItemSelected() { return itemSelected; }
}

class NoCoinState implements VendingMachineState {
    @Override
    public void insertCoin(VendingMachine machine) {
        machine.addCoin();
        machine.setState(new HasCoinState());
    }

    @Override
    public void selectItem(VendingMachine machine) {
        System.out.println("Please insert coin first");
    }

    @Override
    public void dispenseItem(VendingMachine machine) {
        System.out.println("Please insert coin and select item first");
    }
}

class HasCoinState implements VendingMachineState {
    @Override
    public void insertCoin(VendingMachine machine) {
        machine.addCoin();
    }

    @Override
    public void selectItem(VendingMachine machine) {
        machine.selectItemInternal();
        machine.setState(new ItemSelectedState());
    }

    @Override
    public void dispenseItem(VendingMachine machine) {
        System.out.println("Please select item first");
    }
}

class ItemSelectedState implements VendingMachineState {
    @Override
    public void insertCoin(VendingMachine machine) {
        System.out.println("Item already selected, please dispense first");
    }

    @Override
    public void selectItem(VendingMachine machine) {
        System.out.println("Item already selected");
    }

    @Override
    public void dispenseItem(VendingMachine machine) {
        machine.dispenseItemInternal();
        machine.setState(new NoCoinState());
    }
}

// 12. Template Method Pattern
abstract class DataProcessor {
    // Template method
    public final void processData() {
        readData();
        validateData();
        processDataInternal();
        saveData();
        cleanup();
    }

    protected abstract void readData();
    protected abstract void validateData();
    protected abstract void processDataInternal();
    protected abstract void saveData();

    // Hook method with default implementation
    protected void cleanup() {
        System.out.println("Performing default cleanup");
    }
}

class CSVDataProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("Reading data from CSV file");
    }

    @Override
    protected void validateData() {
        System.out.println("Validating CSV data format");
    }

    @Override
    protected void processDataInternal() {
        System.out.println("Processing CSV data: parsing rows and columns");
    }

    @Override
    protected void saveData() {
        System.out.println("Saving processed data to database");
    }

    @Override
    protected void cleanup() {
        System.out.println("Cleaning up CSV file handles");
    }
}

class JSONDataProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("Reading data from JSON file");
    }

    @Override
    protected void validateData() {
        System.out.println("Validating JSON data structure");
    }

    @Override
    protected void processDataInternal() {
        System.out.println("Processing JSON data: parsing objects and arrays");
    }

    @Override
    protected void saveData() {
        System.out.println("Saving processed data to NoSQL database");
    }
}

class XMLDataProcessor extends DataProcessor {
    @Override
    protected void readData() {
        System.out.println("Reading data from XML file");
    }

    @Override
    protected void validateData() {
        System.out.println("Validating XML against schema");
    }

    @Override
    protected void processDataInternal() {
        System.out.println("Processing XML data: parsing elements and attributes");
    }

    @Override
    protected void saveData() {
        System.out.println("Saving processed data to XML database");
    }
}

// 13. Visitor Pattern
interface ComputerPartVisitor {
    void visit(Computer computer);
    void visit(Mouse mouse);
    void visit(Keyboard keyboard);
    void visit(Monitor monitor);
}

interface ComputerPart {
    void accept(ComputerPartVisitor visitor);
}

class Keyboard implements ComputerPart {
    @Override
    public void accept(ComputerPartVisitor visitor) {
        visitor.visit(this);
    }

    public String getType() {
        return "Mechanical Keyboard";
    }
}

class Monitor implements ComputerPart {
    @Override
    public void accept(ComputerPartVisitor visitor) {
        visitor.visit(this);
    }

    public String getResolution() {
        return "4K";
    }
}

class Mouse implements ComputerPart {
    @Override
    public void accept(ComputerPartVisitor visitor) {
        visitor.visit(this);
    }

    public String getDPI() {
        return "16000 DPI";
    }
}

class ComputerSystem implements ComputerPart {
    ComputerPart[] parts;

    public ComputerSystem() {
        parts = new ComputerPart[]{new Mouse(), new Keyboard(), new Monitor()};
    }

    @Override
    public void accept(ComputerPartVisitor visitor) {
        for (ComputerPart part : parts) {
            part.accept(visitor);
        }
        visitor.visit(this);
    }

    public String getConfiguration() {
        return "Gaming PC";
    }
}

class ComputerPartDisplayVisitor implements ComputerPartVisitor {
    @Override
    public void visit(Computer computer) {
        System.out.println("Displaying Computer: " + computer.getConfiguration());
    }

    @Override
    public void visit(Mouse mouse) {
        System.out.println("Displaying Mouse: " + mouse.getDPI());
    }

    @Override
    public void visit(Keyboard keyboard) {
        System.out.println("Displaying Keyboard: " + keyboard.getType());
    }

    @Override
    public void visit(Monitor monitor) {
        System.out.println("Displaying Monitor: " + monitor.getResolution());
    }
}

class ComputerPartPriceVisitor implements ComputerPartVisitor {
    private double totalPrice = 0;

    @Override
    public void visit(Computer computer) {
        totalPrice += 1000; // Base computer price
        System.out.println("Computer base price: $1000");
    }

    @Override
    public void visit(Mouse mouse) {
        totalPrice += 50;
        System.out.println("Mouse price: $50");
    }

    @Override
    public void visit(Keyboard keyboard) {
        totalPrice += 150;
        System.out.println("Keyboard price: $150");
    }

    @Override
    public void visit(Monitor monitor) {
        totalPrice += 300;
        System.out.println("Monitor price: $300");
    }

    public double getTotalPrice() {
        return totalPrice;
    }
}

// 14. Iterator Pattern
interface Iterator<T> {
    boolean hasNext();
    T next();
}

interface Container<T> {
    Iterator<T> getIterator();
}

class NameRepository implements Container<String> {
    private String[] names = {"John", "Jane", "Jim", "Jessica"};

    @Override
    public Iterator<String> getIterator() {
        return new NameIterator();
    }

    private class NameIterator implements Iterator<String> {
        int index = 0;

        @Override
        public boolean hasNext() {
            return index < names.length;
        }

        @Override
        public String next() {
            if (this.hasNext()) {
                return names[index++];
            }
            return null;
        }
    }
}

// 15. Memento Pattern
class TextEditorMemento {
    private String state;

    public TextEditorMemento(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }
}

class TextEditor {
    private StringBuilder content = new StringBuilder();

    public void write(String text) {
        content.append(text);
    }

    public String getContent() {
        return content.toString();
    }

    public TextEditorMemento save() {
        return new TextEditorMemento(content.toString());
    }

    public void restore(TextEditorMemento memento) {
        content = new StringBuilder(memento.getState());
    }
}

class TextEditorHistory {
    private List<TextEditorMemento> history = new ArrayList<>();
    private int currentIndex = -1;

    public void save(TextEditorMemento memento) {
        // Remove any history after current index (for undo/redo)
        while (currentIndex < history.size() - 1) {
            history.remove(history.size() - 1);
        }
        history.add(memento);
        currentIndex++;
    }

    public TextEditorMemento undo() {
        if (currentIndex > 0) {
            currentIndex--;
            return history.get(currentIndex);
        }
        return null;
    }

    public TextEditorMemento redo() {
        if (currentIndex < history.size() - 1) {
            currentIndex++;
            return history.get(currentIndex);
        }
        return null;
    }
}

public class DesignPatterns {

    // ==================== ADDITIONAL PATTERN DEMONSTRATIONS ====================

    public static void demonstrateProxyPattern() {
        System.out.println("\n9. Proxy Pattern - Virtual Proxy");
        Image image1 = new ProxyImage("photo1.jpg");
        Image image2 = new ProxyImage("photo2.jpg");

        // Image will be loaded from disk only when displayed
        System.out.println("First display of image1:");
        image1.display();

        System.out.println("Second display of image1 (cached):");
        image1.display();

        System.out.println("First display of image2:");
        image2.display();
    }

    public static void demonstrateCompositePattern() {
        System.out.println("\n10. Composite Pattern - Employee Hierarchy");

        Employee developer1 = new Developer("John Doe", 50000);
        Employee developer2 = new Developer("Jane Smith", 55000);

        Manager manager1 = new Manager("Mike Johnson", 80000);
        manager1.addSubordinate(developer1);
        manager1.addSubordinate(developer2);

        Manager manager2 = new Manager("Sarah Wilson", 85000);
        Employee developer3 = new Developer("Bob Brown", 52000);
        manager2.addSubordinate(developer3);

        Manager ceo = new Manager("Alice Cooper", 120000);
        ceo.addSubordinate(manager1);
        ceo.addSubordinate(manager2);

        System.out.println("Company Structure:");
        ceo.showDetails();

        System.out.println("Total company salary: $" + ceo.getSalary());
    }

    public static void demonstrateStatePattern() {
        System.out.println("\n11. State Pattern - Vending Machine");

        VendingMachine machine = new VendingMachine();

        System.out.println("Initial state: No coin inserted");

        machine.selectItem(); // Should fail
        machine.dispenseItem(); // Should fail

        machine.insertCoin(); // Now has coin
        machine.selectItem(); // Select item
        machine.dispenseItem(); // Dispense item

        System.out.println("Trying to dispense again without coin:");
        machine.dispenseItem(); // Should fail

        machine.insertCoin();
        machine.insertCoin(); // Insert multiple coins
        machine.selectItem();
        machine.dispenseItem();
    }

    public static void demonstrateTemplateMethodPattern() {
        System.out.println("\n12. Template Method Pattern - Data Processing");

        DataProcessor csvProcessor = new CSVDataProcessor();
        DataProcessor jsonProcessor = new JSONDataProcessor();
        DataProcessor xmlProcessor = new XMLDataProcessor();

        System.out.println("Processing CSV data:");
        csvProcessor.processData();

        System.out.println("\nProcessing JSON data:");
        jsonProcessor.processData();

        System.out.println("\nProcessing XML data:");
        xmlProcessor.processData();
    }

    public static void demonstrateVisitorPattern() {
        System.out.println("\n13. Visitor Pattern - Computer Parts");

        ComputerSystem computer = new ComputerSystem();

        ComputerPartDisplayVisitor displayVisitor = new ComputerPartDisplayVisitor();
        ComputerPartPriceVisitor priceVisitor = new ComputerPartPriceVisitor();

        System.out.println("Displaying computer parts:");
        computer.accept(displayVisitor);

        System.out.println("\nCalculating total price:");
        computer.accept(priceVisitor);
        System.out.println("Total price: $" + priceVisitor.getTotalPrice());
    }

    public static void demonstrateIteratorPattern() {
        System.out.println("\n14. Iterator Pattern - Name Repository");

        NameRepository repository = new NameRepository();
        Iterator<String> iterator = repository.getIterator();

        System.out.println("Iterating through names:");
        while (iterator.hasNext()) {
            String name = iterator.next();
            System.out.println("Name: " + name);
        }
    }

    public static void demonstrateMementoPattern() {
        System.out.println("\n15. Memento Pattern - Text Editor with Undo/Redo");

        TextEditor editor = new TextEditor();
        TextEditorHistory history = new TextEditorHistory();

        // Write some text
        editor.write("Hello ");
        history.save(editor.save());
        System.out.println("Content: " + editor.getContent());

        editor.write("World!");
        history.save(editor.save());
        System.out.println("Content: " + editor.getContent());

        editor.write(" How are you?");
        history.save(editor.save());
        System.out.println("Content: " + editor.getContent());

        // Undo
        TextEditorMemento undoMemento = history.undo();
        if (undoMemento != null) {
            editor.restore(undoMemento);
            System.out.println("After undo: " + editor.getContent());
        }

        // Undo again
        undoMemento = history.undo();
        if (undoMemento != null) {
            editor.restore(undoMemento);
            System.out.println("After second undo: " + editor.getContent());
        }

        // Redo
        TextEditorMemento redoMemento = history.redo();
        if (redoMemento != null) {
            editor.restore(redoMemento);
            System.out.println("After redo: " + editor.getContent());
        }
    }

    public static void demonstrateStructuralPatterns() {
        System.out.println("=== Structural Patterns ===");

        // Adapter
        System.out.println("Adapter Pattern:");
        AudioPlayer audioPlayer = new AudioPlayer();
        audioPlayer.play("mp3", "song.mp3");
        audioPlayer.play("mp4", "movie.mp4");
        audioPlayer.play("vlc", "video.vlc");
        System.out.println();

        // Decorator
        System.out.println("Decorator Pattern:");
        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());

        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());

        coffee = new WhipDecorator(coffee);
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());

        coffee = new VanillaDecorator(coffee);
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());
        System.out.println();
    }

    public static void demonstrateBehavioralPatterns() {
        System.out.println("=== Behavioral Patterns ===");

        // Observer
        System.out.println("Observer Pattern:");
        NewsAgency agency = new NewsAgency();
        NewsChannel channel1 = new NewsChannel("CNN");
        NewsChannel channel2 = new NewsChannel("BBC");

        agency.attach(channel1);
        agency.attach(channel2);
        agency.setNews("Breaking News: Design Patterns are awesome!");
        System.out.println();

        // Strategy
        System.out.println("Strategy Pattern:");
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(new Item("Book", 50));
        cart.addItem(new Item("Pen", 10));

        cart.setPaymentStrategy(new CreditCardPayment("1234-5678-9012-3456"));
        cart.checkout();

        cart.setPaymentStrategy(new PayPalPayment("user@example.com"));
        cart.checkout();
        System.out.println();

        // Command
        System.out.println("Command Pattern:");
        Light light = new Light();
        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);

        RemoteControl remote = new RemoteControl();

        remote.setCommand(lightOn);
        remote.pressButton();

        remote.setCommand(lightOff);
        remote.pressButton();

        remote.pressUndo();
        System.out.println();
    }

    // ==================== MAIN METHOD WITH ALL DEMONSTRATIONS ====================

    public static void main(String[] args) {
        System.out.println("=== Design Patterns Comprehensive Demonstration ===\n");

        // Original demonstrations
        demonstrateCreationalPatterns();
        demonstrateStructuralPatterns();
        demonstrateBehavioralPatterns();

        // Additional pattern demonstrations
        demonstrateProxyPattern();
        demonstrateCompositePattern();
        demonstrateStatePattern();
        demonstrateTemplateMethodPattern();
        demonstrateVisitorPattern();
        demonstrateIteratorPattern();
        demonstrateMementoPattern();

        System.out.println("\n=== All Design Pattern Demonstrations Completed ===");
    }

    public static void demonstrateCreationalPatterns() {

        // Singleton
        System.out.println("Singleton Pattern:");
        Singleton singleton1 = Singleton.getInstance();
        Singleton singleton2 = Singleton.getInstance();
        System.out.println("Same instance: " + (singleton1 == singleton2));
        singleton1.setData("Updated Data");
        System.out.println("Data from second instance: " + singleton2.getData());
        System.out.println();

        // Factory
        System.out.println("Factory Pattern:");
        ShapeFactory factory = new ShapeFactory();
        Shape circle = factory.createShape("circle");
        Shape square = factory.createShape("square");
        circle.draw();
        square.draw();
        System.out.println();

        // Builder
        System.out.println("Builder Pattern:");
        Computer computer = new Computer.Builder()
                .cpu("Intel i7")
                .ram("16GB")
                .storage("512GB SSD")
                .graphicsCard("NVIDIA RTX 3080")
                .wifi(true)
                .bluetooth(true)
                .build();
        System.out.println(computer);
        System.out.println();

        // Structural Patterns
        System.out.println("2. Structural Patterns");

        // Adapter
        System.out.println("Adapter Pattern:");
        AudioPlayer audioPlayer = new AudioPlayer();
        audioPlayer.play("mp3", "song.mp3");
        audioPlayer.play("mp4", "movie.mp4");
        audioPlayer.play("vlc", "video.vlc");
        System.out.println();

        // Decorator
        System.out.println("Decorator Pattern:");
        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());

        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());

        coffee = new WhipDecorator(coffee);
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());

        coffee = new VanillaDecorator(coffee);
        System.out.println(coffee.getDescription() + " $" + coffee.getCost());
        System.out.println();

        // Behavioral Patterns
        System.out.println("3. Behavioral Patterns");

        // Observer
        System.out.println("Observer Pattern:");
        NewsAgency agency = new NewsAgency();
        NewsChannel channel1 = new NewsChannel("CNN");
        NewsChannel channel2 = new NewsChannel("BBC");

        agency.attach(channel1);
        agency.attach(channel2);
        agency.setNews("Breaking News: Design Patterns are awesome!");
        System.out.println();

        // Strategy
        System.out.println("Strategy Pattern:");
        ShoppingCart cart = new ShoppingCart();
        cart.addItem(new Item("Book", 50));
        cart.addItem(new Item("Pen", 10));

        cart.setPaymentStrategy(new CreditCardPayment("1234-5678-9012-3456"));
        cart.checkout();

        cart.setPaymentStrategy(new PayPalPayment("user@example.com"));
        cart.checkout();
        System.out.println();

        // Command
        System.out.println("Command Pattern:");
        Light light = new Light();
        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);

        RemoteControl remote = new RemoteControl();

        remote.setCommand(lightOn);
        remote.pressButton();

        remote.setCommand(lightOff);
        remote.pressButton();

        remote.pressUndo();
    }
}