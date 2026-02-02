// Package declaration for service layer
package service;

// Import all required JDBC classes
import java.sql.*;

// Import database connection utility class
import db.DBConnection;

// ExpenseService class handles business logic related to members and expenses
public class ExpenseService {

    // Connection object for database operations
    Connection con;

    // Constructor – initializes database connection
    public ExpenseService() {
        con = DBConnection.getConnection();
    }

    // Method to add a new member to the members table
    public void addMember(int id, String name) throws Exception {

        // PreparedStatement to insert member details
        PreparedStatement ps =
                con.prepareStatement("INSERT INTO members VALUES(?,?)");

        // Set values for placeholders
        ps.setInt(1, id);
        ps.setString(2, name);

        // Execute insert query
        ps.executeUpdate();
    }

    // Method to add an expense record
    public void addExpense(String desc, double amt, int paidBy)
            throws Exception {

        // PreparedStatement to insert expense details
        PreparedStatement ps = con.prepareStatement(
                "INSERT INTO expenses(description,amount,paid_by) VALUES(?,?,?)");

        // Set values for placeholders
        ps.setString(1, desc);
        ps.setDouble(2, amt);
        ps.setInt(3, paidBy);

        // Execute insert query
        ps.executeUpdate();
    }

    // Method to calculate expense split among members
    public void calculateSplit() throws Exception {

        // Create Statement object
        Statement st = con.createStatement();

        // Query to get total number of members
        ResultSet rs1 = st.executeQuery("SELECT COUNT(*) FROM members");
        rs1.next();
        int members = rs1.getInt(1);

        // Query to get total expense amount
        ResultSet rs2 = st.executeQuery("SELECT SUM(amount) FROM expenses");
        rs2.next();
        double total = rs2.getDouble(1);

        // Calculate per-person share
        double share = total / members;

        // Display total and individual share
        System.out.println("\nTotal Expense: ₹" + total);
        System.out.println("Each Person Share: ₹" + share);

        // Query to get total amount paid by each member
        ResultSet rs3 = st.executeQuery(
                "SELECT m.name, IFNULL(SUM(e.amount),0) " +
                "FROM members m LEFT JOIN expenses e " +
                "ON m.mid = e.paid_by GROUP BY m.mid");

        // Display settlement details
        System.out.println("\n--- Settlement ---");
        while (rs3.next()) {

            String name = rs3.getString(1);
            double paid = rs3.getDouble(2);

            // Calculate balance (positive = gets money, negative = owes money)
            double balance = paid - share;

            if (balance > 0)
                System.out.println(name + " gets ₹" + balance);
            else
                System.out.println(name + " owes ₹" + (-balance));
        }
    }

    // Method to clear all records from database
    public void clearAllData() throws Exception {

        // Create Statement object
        Statement st = con.createStatement();

        // Delete expenses first (foreign key dependency)
        st.executeUpdate("DELETE FROM expenses");

        // Delete members next
        st.executeUpdate("DELETE FROM members");

        // Confirmation message
        System.out.println("All data cleared successfully");
    }
}
