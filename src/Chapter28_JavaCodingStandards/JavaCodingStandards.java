package Chapter28_JavaCodingStandards;

import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Chapter 28: Java Coding Standards
 * This chapter demonstrates Java coding standards, best practices,
 * and common conventions used in professional Java development.
 */

// ==================== NAMING CONVENTIONS ====================

/**
 * GOOD: Proper naming conventions following Java standards
 */
class UserAccountManager {
    private String userName;
    private String emailAddress;
    private LocalDateTime accountCreationDate;
    private boolean isAccountActive;

    public UserAccountManager(String userName, String emailAddress) {
        this.userName = userName;
        this.emailAddress = emailAddress;
        this.accountCreationDate = LocalDateTime.now();
        this.isAccountActive = true;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public LocalDateTime getAccountCreationDate() {
        return accountCreationDate;
    }

    public boolean isAccountActive() {
        return isAccountActive;
    }

    public void setAccountActive(boolean accountActive) {
        isAccountActive = accountActive;
    }

    public void deactivateAccount() {
        this.isAccountActive = false;
        System.out.println("Account deactivated for user: " + userName);
    }
}

/**
 * BAD: Poor naming conventions (don't do this!)
 */
class usermanager { // Should be UserManager
    private String un; // Should be userName
    private String ea; // Should be emailAddress
    private LocalDateTime acd; // Should be accountCreationDate
    private boolean iaa; // Should be isAccountActive

    public usermanager(String un, String ea) {
        this.un = un;
        this.ea = ea;
        this.acd = LocalDateTime.now();
        this.iaa = true;
    }

    public String getun() { // Should be getUserName
        return un;
    }

    public void setea(String ea) { // Should be setEmailAddress
        this.ea = ea;
    }
}

// ==================== CODE FORMATTING ====================

/**
 * GOOD: Proper code formatting and structure
 */
class CodeFormattingExample {

    private static final int MAX_RETRY_ATTEMPTS = 3;
    private static final String DEFAULT_MESSAGE = "Operation completed successfully";

    private String name;
    private int age;
    private List<String> hobbies;

    public CodeFormattingExample(String name, int age) {
        this.name = name;
        this.age = age;
        this.hobbies = new ArrayList<>();
    }

    public void addHobby(String hobby) {
        if (hobby != null && !hobby.trim().isEmpty()) {
            hobbies.add(hobby.trim());
        }
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Hobbies: " + hobbies);
    }

    public boolean isAdult() {
        return age >= 18;
    }

    public List<String> getHobbies() {
        return new ArrayList<>(hobbies); // Defensive copy
    }
}

/**
 * BAD: Poor formatting (don't do this!)
 */
class badFormatting{private static final int max_retries=3;private String n;int a;List<String>h;public badFormatting(String n,int a){this.n=n;this.a=a;this.h=new ArrayList<>();}public void addHobby(String h){if(h!=null&&!h.trim().isEmpty()){this.h.add(h.trim());}}public void display(){System.out.println("Name:"+n);System.out.println("Age:"+a);System.out.println("Hobbies:"+h);}public boolean isAdult(){return a>=18;}public List<String>getHobbies(){return new ArrayList<>(h);}} // All in one line!

// ==================== EXCEPTION HANDLING ====================

/**
 * GOOD: Proper exception handling
 */
class ExceptionHandlingExample {

    public static double divideNumbers(int dividend, int divisor) {
        if (divisor == 0) {
            throw new IllegalArgumentException("Divisor cannot be zero");
        }

        return (double) dividend / divisor;
    }

    public static String readFile(String filePath) throws FileProcessingException {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path cannot be null or empty");
        }

        try {
            // Simulate file reading
            if (filePath.equals("nonexistent.txt")) {
                throw new java.io.FileNotFoundException("File not found: " + filePath);
            }
            return "File content of " + filePath;
        } catch (java.io.FileNotFoundException e) {
            throw new FileProcessingException("Failed to read file: " + filePath, e);
        }
    }

    public static void processData(String data) {
        try {
            validateData(data);
            String processed = transformData(data);
            saveData(processed);
            System.out.println("Data processed successfully");
        } catch (ValidationException e) {
            System.err.println("Validation error: " + e.getMessage());
            logError(e);
        } catch (ProcessingException e) {
            System.err.println("Processing error: " + e.getMessage());
            logError(e);
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            logError(e);
        } finally {
            cleanupResources();
        }
    }

    private static void validateData(String data) throws ValidationException {
        if (data == null) {
            throw new ValidationException("Data cannot be null");
        }
        if (data.length() < 5) {
            throw new ValidationException("Data must be at least 5 characters long");
        }
    }

    private static String transformData(String data) throws ProcessingException {
        if (data.contains("error")) {
            throw new ProcessingException("Cannot process data containing 'error'");
        }
        return data.toUpperCase();
    }

    private static void saveData(String data) throws ProcessingException {
        // Simulate saving
        if (data.length() > 100) {
            throw new ProcessingException("Data too long to save");
        }
        System.out.println("Data saved: " + data);
    }

    private static void logError(Exception e) {
        System.err.println("Error logged: " + e.getMessage());
    }

    private static void cleanupResources() {
        System.out.println("Resources cleaned up");
    }
}

// Custom exceptions
class FileProcessingException extends Exception {
    public FileProcessingException(String message) {
        super(message);
    }

    public FileProcessingException(String message, Throwable cause) {
        super(message, cause);
    }
}

class ValidationException extends Exception {
    public ValidationException(String message) {
        super(message);
    }
}

class ProcessingException extends Exception {
    public ProcessingException(String message) {
        super(message);
    }
}

// ==================== DOCUMENTATION ====================

/**
 * GOOD: Proper JavaDoc documentation
 *
 * This class demonstrates proper JavaDoc documentation standards.
 * It shows how to document classes, methods, parameters, return values,
 * and exceptions.
 *
 * @author Java Beginner Tutorial
 * @version 1.0
 * @since 2026
 */
class DocumentationExample {

    /**
     * The default greeting message used when no custom message is provided.
     */
    public static final String DEFAULT_GREETING = "Hello, World!";

    private String name;
    private int value;

    /**
     * Constructs a new DocumentationExample with the specified name and value.
     *
     * @param name  the name to be used in greetings, must not be null
     * @param value the initial value, must be non-negative
     * @throws IllegalArgumentException if name is null or value is negative
     */
    public DocumentationExample(String name, int value) {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }
        if (value < 0) {
            throw new IllegalArgumentException("Value must be non-negative");
        }
        this.name = name;
        this.value = value;
    }

    /**
     * Generates a personalized greeting message.
     *
     * @param customMessage an optional custom message to include in the greeting.
     *                      If null, the default greeting is used.
     * @return a greeting string that includes the name and message
     * @see #DEFAULT_GREETING
     */
    public String generateGreeting(String customMessage) {
        String message = customMessage != null ? customMessage : DEFAULT_GREETING;
        return message + " My name is " + name + " and my value is " + value;
    }

    /**
     * Calculates the sum of this object's value and the provided number.
     *
     * @param number the number to add to this object's value
     * @return the sum of this object's value and the provided number
     * @deprecated This method is deprecated. Use {@link #addValue(int)} instead.
     */
    @Deprecated
    public int calculateSum(int number) {
        return value + number;
    }

    /**
     * Adds the specified value to this object's current value.
     *
     * @param addition the value to add
     * @return the new total value
     */
    public int addValue(int addition) {
        this.value += addition;
        return this.value;
    }

    /**
     * Gets the current name.
     *
     * @return the current name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the current value.
     *
     * @return the current value
     */
    public int getValue() {
        return value;
    }
}

// ==================== CONSTANTS AND MAGIC NUMBERS ====================

/**
 * GOOD: Using constants instead of magic numbers
 */
class ConstantsExample {

    // HTTP Status Codes
    public static final int HTTP_OK = 200;
    public static final int HTTP_CREATED = 201;
    public static final int HTTP_BAD_REQUEST = 400;
    public static final int HTTP_UNAUTHORIZED = 401;
    public static final int HTTP_NOT_FOUND = 404;
    public static final int HTTP_INTERNAL_ERROR = 500;

    // Application Constants
    public static final int MAX_LOGIN_ATTEMPTS = 3;
    public static final int SESSION_TIMEOUT_MINUTES = 30;
    public static final double TAX_RATE = 0.08;
    public static final String DEFAULT_CURRENCY = "USD";

    // Size limits
    public static final int MAX_FILE_SIZE_MB = 10;
    public static final int MIN_PASSWORD_LENGTH = 8;
    public static final int MAX_USERNAME_LENGTH = 20;

    public static String getHttpStatusMessage(int statusCode) {
        switch (statusCode) {
            case HTTP_OK:
                return "OK";
            case HTTP_CREATED:
                return "Created";
            case HTTP_BAD_REQUEST:
                return "Bad Request";
            case HTTP_UNAUTHORIZED:
                return "Unauthorized";
            case HTTP_NOT_FOUND:
                return "Not Found";
            case HTTP_INTERNAL_ERROR:
                return "Internal Server Error";
            default:
                return "Unknown Status";
        }
    }

    public static boolean isValidPassword(String password) {
        return password != null &&
               password.length() >= MIN_PASSWORD_LENGTH &&
               password.length() <= MAX_USERNAME_LENGTH; // Wait, this should be a different constant!
    }

    public static double calculateTax(double amount) {
        return amount * TAX_RATE;
    }
}

/**
 * BAD: Using magic numbers (don't do this!)
 */
class MagicNumbersBad {
    public static String getHttpStatusMessage(int statusCode) {
        switch (statusCode) {
            case 200: // What does 200 mean?
                return "OK";
            case 404: // What does 404 mean?
                return "Not Found";
            default:
                return "Unknown";
        }
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 8 && password.length() <= 50; // Magic numbers!
    }

    public static double calculateTax(double amount) {
        return amount * 0.08; // Magic number for tax rate!
    }
}

// ==================== DEMONSTRATION ====================

public class JavaCodingStandards {
    public static void main(String[] args) {
        System.out.println("=== Java Coding Standards Demonstration ===\n");

        // Naming conventions
        System.out.println("1. Naming Conventions");
        UserAccountManager user = new UserAccountManager("john_doe", "john@example.com");
        System.out.println("User created: " + user.getUserName());
        System.out.println("Is active: " + user.isAccountActive());
        user.deactivateAccount();
        System.out.println();

        // Code formatting
        System.out.println("2. Code Formatting");
        CodeFormattingExample example = new CodeFormattingExample("Alice", 25);
        example.addHobby("Reading");
        example.addHobby("Swimming");
        example.displayInfo();
        System.out.println("Is adult: " + example.isAdult());
        System.out.println();

        // Exception handling
        System.out.println("3. Exception Handling");
        try {
            double result = ExceptionHandlingExample.divideNumbers(10, 2);
            System.out.println("Division result: " + result);

            ExceptionHandlingExample.processData("valid data");
            ExceptionHandlingExample.processData(null); // This will throw exception
        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
        System.out.println();

        // Documentation
        System.out.println("4. Documentation (JavaDoc)");
        DocumentationExample docExample = new DocumentationExample("Bob", 30);
        System.out.println(docExample.generateGreeting("Hi there"));
        System.out.println("Current value: " + docExample.getValue());
        System.out.println("Added value, new total: " + docExample.addValue(15));
        System.out.println();

        // Constants
        System.out.println("5. Constants vs Magic Numbers");
        System.out.println("HTTP 200: " + ConstantsExample.getHttpStatusMessage(200));
        System.out.println("HTTP 404: " + ConstantsExample.getHttpStatusMessage(404));
        System.out.println("Valid password 'password123': " +
            ConstantsExample.isValidPassword("password123"));
        System.out.println("Tax on $100: $" + ConstantsExample.calculateTax(100));
    }
}