// Package declaration – entry point package
package main;

// Import Scanner class for user input
import java.util.Scanner;

// Import ExpenseService from service package
import service.ExpenseService;

// Main application class
public class MainApp {

    // Main method – program execution starts here
    public static void main(String[] args) {

        // Scanner object to read input from keyboard
        Scanner sc = new Scanner(System.in);

        // ExpenseService object to handle business logic
        ExpenseService es = new ExpenseService();

        // Infinite loop to keep menu running until user exits
        while (true) {

            // Display menu options
            System.out.println("\n1.Add Member");
            System.out.println("2.Add Expense");
            System.out.println("3.Calculate Split");
            System.out.println("4.Clear database");
            System.out.println("5.Exit");

            // Read user choice
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine(); // Consume leftover newline

            try {
                // Switch case to perform actions based on choice
                switch (ch) {

                    // Case 1: Add a new member
                    case 1:
                        System.out.print("Member ID: ");
                        int id = sc.nextInt();
                        sc.nextLine(); // Consume newline

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        // Call service method to add member
                        es.addMember(id, name);
                        System.out.println("Member Added");
                        break;

                    // Case 2: Add an expense
                    case 2:
                        System.out.print("Description: ");
                        String desc = sc.nextLine();

                        System.out.print("Amount: ");
                        double amt = sc.nextDouble();

                        System.out.print("Paid By (Member ID): ");
                        int pid = sc.nextInt();

                        // Call service method to add expense
                        es.addExpense(desc, amt, pid);
                        System.out.println("Expense Added");
                        break;

                    // Case 3: Calculate expense split
                    case 3:
                        es.calculateSplit();
                        break;

                    // Case 4: Clear all stored data
                    case 4:
                        System.out.print("Are you sure? (yes/no): ");
                        String confirm = sc.next();

                        // Confirmation before deleting data
                        if (confirm.equalsIgnoreCase("yes")) {
                            es.clearAllData();
                        } else {
                            System.out.println("Clear operation cancelled");
                        }
                        break;

                    // Case 5: Exit the application
                    case 5:
                        System.out.println("Thank You");
                        sc.close();      // Close scanner
                        System.exit(0);  // Terminate program
                }
            } 
            // Catch block to handle runtime exceptions
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
