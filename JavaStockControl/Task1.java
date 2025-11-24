import java.util.Scanner;
import java.util.InputMismatchException;

public class Task1 {
    public static void main(String[] args) {

        int choice = 0; // Stores user menu selection
        Scanner input = new Scanner(System.in); // Scanner for user input
        
        // Menu loop - runs until the user selects option 3 (Exit)
        do {
            // Display the stock control menu
            System.out.println("==================");
            System.out.println("Stock Control Menu");
            System.out.println("==================");
            System.out.println("1. Enter Stock Data");
            System.out.println("2. Enter Sales Data");
            System.out.println("3. Exit");
            System.out.println("==================");
            System.out.print("Enter your choice: ");

            try {
                choice = input.nextInt(); // Read user input (menu choice)
                input.nextLine(); // Consume the newline character

                // Handle menu selection using switch-case
                switch (choice) {
                    case 1:
                        System.out.println();
                        enterStockData(); // Call method to enter stock data
                        System.out.println();
                        break;

                    case 2:
                        System.out.println();
                        enterSalesData(); // Call method to enter sales data
                        System.out.println();
                        break;

                    case 3:
                        System.out.println();
                        System.out.println("Exiting the program, goodbye.");
                        System.out.println();
                        break;

                    default:
                        // Handle invalid menu choice
                        System.out.println();
                        System.out.println("Wrong value entered. Please select 1, 2, or 3.");
                        System.out.println();
                        break;
                }    
            } catch (InputMismatchException e) {
                // Handle invalid input (e.g., entering a letter instead of a number)
                System.out.println();
                System.out.println("Invalid input. Please enter a valid number (1, 2, or 3).");
                System.out.println();
                input.nextLine(); // Clear invalid input
            }

        } while (choice != 3); // Exit loop when user selects option 3 (Exit)
      
        input.close();
    } 
    
    // Method to handle stock data entry
    public static void enterStockData() {
        System.out.println("You selected Option 1 - Enter Stock Data");   
        // Future implementation for stock data input will go here
    }

    // Method to handle sales data entry
    public static void enterSalesData() {
        System.out.println("You selected Option 2 - Enter Sales Data");   
        // Future implementation for sales data input will go here

    }
}
