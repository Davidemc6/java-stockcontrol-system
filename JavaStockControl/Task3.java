import java.util.Scanner;
import java.util.InputMismatchException;

public class Task3 {
    // Constants and arrays to store stock and sales information
    static final int MAX_ITEMS = 10; // Maximum number of stock items
    static String[] itemCodes = new String[MAX_ITEMS]; 
    static int[] stockLevels = new int[MAX_ITEMS]; 
    static double[] unitCosts = new double[MAX_ITEMS]; 
    static double[] unitPrices = new double[MAX_ITEMS]; 
    static int[] thresholds = new int[MAX_ITEMS]; 
    static int[] reorderQuantities = new int[MAX_ITEMS]; 
    static int itemCount = 0; // Counter to track number of items entered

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
                        enterStockData(input); // Call method to enter stock data
                        System.out.println();
                        break;

                    case 2:
                        System.out.println();
                        enterSalesData(input); // Call method to enter sales data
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
    } 

    // Method to enter stock data
    public static void enterStockData(Scanner input) {
        System.out.println("Enter stock data for up to " + MAX_ITEMS + " items:");

        // Loop to enter stock details until MAX_ITEMS is reached
        while (itemCount < MAX_ITEMS) {
            try {
                System.out.println("Entering data for item " + (itemCount + 1) + ":");

                // Collect stock data from user
                System.out.print("Enter item code: ");
                itemCodes[itemCount] = input.nextLine();

                System.out.print("Enter stock level: ");
                stockLevels[itemCount] = input.nextInt();

                System.out.print("Enter unit cost: ");
                unitCosts[itemCount] = input.nextDouble();

                System.out.print("Enter unit price: ");
                unitPrices[itemCount] = input.nextDouble();

                System.out.print("Enter threshold: ");
                thresholds[itemCount] = input.nextInt();

                System.out.print("Enter reorder quantity: ");
                reorderQuantities[itemCount] = input.nextInt();

                input.nextLine(); // Consume newline
                
                itemCount++; // Increment the count of items entered

                System.out.println("Item added successfully.");

            } catch (InputMismatchException e) {
                // Handle incorrect data type input
                System.out.println("Invalid input. Please enter the correct data type.");
                input.nextLine(); // Clear invalid input
            }
        }

        // Calculate and display total stock value
        double totalCost = 0; // Variable to store total stock cost
        for (int i = 0; i < itemCount; i++) {
            totalCost += stockLevels[i] * unitCosts[i]; // Multiply stock by cost per unit
        }
        System.out.printf("The total cost of stock is %.2f\n", totalCost);
    }

    // Method to enter sales data
    public static void enterSalesData(Scanner input) {
        // Check if stock data is available before proceeding
        if (itemCount == 0) {
            System.out.println("No stock data available. Please enter stock data first.");
            return;
        }

        double totalSales = 0; // Variable to store total sales value
        int[] sales = new int[itemCount]; // Array to store sales per item

        System.out.println("Enter sales data:");
        for (int i = 0; i < itemCount; i++) {
            try {
                System.out.print("Enter quantity sold for item " + itemCodes[i] + ": ");
                sales[i] = input.nextInt();

                // Validate that sales quantity is within the available stock range
                if (sales[i] < 0 || sales[i] > stockLevels[i]) {
                    System.out.println("Invalid quantity. Must be between 0 and current stock level.");
                    i--; // Repeat input for this item
                } else {
                    stockLevels[i] -= sales[i]; // Deduct sold items from stock
                    totalSales += sales[i] * unitPrices[i]; // Compute total sales value
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid quantity.");
                input.nextLine(); // Consume invalid input
                i--; // Repeat input for this item
            }
        }

        // Display total sales revenue
        System.out.printf("Total sales amount: %.2f\n", totalSales);

        // Generate and display the reorder list
        System.out.println("Reorder List:");
        System.out.println("----------------------------------------------------------------------------------");
        System.out.printf("%-10s %-15s %-15s %-10s %-15s %-10s %-10s \n", "#", "Item", "Current level", "Threshold", "Reorder Qty", "Unit Cost", "Subtotal");
        System.out.println("----------------------------------------------------------------------------------");

        int reorderCount = 0; // Count of items to reorder
        double totalReorderCost = 0; // Variable to store total reorder cost

        // Check each item to see if it falls below threshold
        for (int i = 0; i < itemCount; i++) {
            if (stockLevels[i] < thresholds[i]) {
                double subtotal = reorderQuantities[i] * unitCosts[i]; // Compute cost of reorder
                totalReorderCost += subtotal; // Add to total reorder cost
                reorderCount++;

                // Display reorder details in a table format
                System.out.printf("%-10d %-15s %-15d %-10d %-15d %.2f %10s \n", reorderCount, itemCodes[i], stockLevels[i], thresholds[i], reorderQuantities[i], unitCosts[i], subtotal);
            }
        }

        System.out.println("----------------------------------------------------------------------------------");
        System.out.printf("                                                                     Total cost: %.2f\n", totalReorderCost);
    }
}
