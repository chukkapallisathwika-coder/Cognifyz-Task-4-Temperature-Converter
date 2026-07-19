import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * ============================================================================
 * Cognifyz Software Development Internship - Task 4
 * Project      : Temperature Converter
 * Description  : A console-based Java application that converts temperatures
 *                between Celsius and Fahrenheit. The program keeps running
 *                until the user chooses to exit, and it validates all user
 *                input to prevent crashes on bad data.
 * Author       : Cognifyz Intern - Sathwika Chukkapalli
 * ============================================================================
 */
public class TemperatureConverter {

    // Single Scanner instance shared by the whole program.
    // Keeping only one Scanner open avoids resource leaks and input glitches.
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Entry point of the application.
     * Displays the menu in a loop until the user selects the Exit option.
     */
    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("       WELCOME TO THE TEMPERATURE CONVERTER   ");
        System.out.println("=============================================");

        boolean keepRunning = true;

        while (keepRunning) {
            printMenu();
            int choice = readMenuChoice();

            switch (choice) {
                case 1:
                    handleCelsiusToFahrenheit();
                    break;
                case 2:
                    handleFahrenheitToCelsius();
                    break;
                case 3:
                    keepRunning = false;
                    System.out.println("\nThank you for using the Temperature Converter. Goodbye!");
                    break;
                default:
                    // This branch should not be reached because readMenuChoice()
                    // already validates the range, but it is kept as a safety net.
                    System.out.println("\nInvalid choice. Please select a valid option.");
            }
        }

        scanner.close();
    }

    /**
     * Prints the main menu options to the console.
     */
    private static void printMenu() {
        System.out.println("\n---------------------------------------------");
        System.out.println("MENU");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("3. Exit");
        System.out.println("---------------------------------------------");
        System.out.print("Enter your choice (1-3): ");
    }

    /**
     * Reads and validates the user's menu choice.
     * Keeps asking until a valid integer between 1 and 3 is entered.
     *
     * @return a validated menu choice (1, 2, or 3)
     */
    private static int readMenuChoice() {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= 1 && choice <= 3) {
                    return choice;
                }
                System.out.print("Invalid option. Please enter a number between 1 and 3: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a whole number (1, 2, or 3): ");
            }
        }
    }

    /**
     * Handles the Celsius -> Fahrenheit conversion workflow:
     * prompts the user for a Celsius value, converts it, and prints the result.
     */
    private static void handleCelsiusToFahrenheit() {
        double celsius = readTemperature("Enter temperature in Celsius: ");
        double fahrenheit = celsiusToFahrenheit(celsius);
        // Note: Plain "C"/"F" labels (instead of the degree symbol) are used
        // intentionally so the output displays correctly on every console,
        // regardless of the system's default character encoding.
        System.out.printf("%.2f C is equal to %.2f F%n", celsius, fahrenheit);
    }

    /**
     * Handles the Fahrenheit -> Celsius conversion workflow:
     * prompts the user for a Fahrenheit value, converts it, and prints the result.
     */
    private static void handleFahrenheitToCelsius() {
        double fahrenheit = readTemperature("Enter temperature in Fahrenheit: ");
        double celsius = fahrenheitToCelsius(fahrenheit);
        System.out.printf("%.2f F is equal to %.2f C%n", fahrenheit, celsius);
    }

    /**
     * Prompts the user for a temperature value and validates that it is a
     * proper numeric (double) value. Re-prompts on invalid input.
     *
     * @param prompt the message shown to the user
     * @return a validated double value entered by the user
     */
    private static double readTemperature(String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                value = Double.parseDouble(input);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid numeric temperature (e.g., 36.6 or -12).");
            }
        }
        return value;
    }

    /**
     * Converts a temperature from Celsius to Fahrenheit.
     * Formula: F = (C * 9/5) + 32
     *
     * @param celsius temperature in Celsius
     * @return equivalent temperature in Fahrenheit
     */
    private static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    /**
     * Converts a temperature from Fahrenheit to Celsius.
     * Formula: C = (F - 32) * 5/9
     *
     * @param fahrenheit temperature in Fahrenheit
     * @return equivalent temperature in Celsius
     */
    private static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }
}
