package problem2;

import java.util.ArrayList;

public class Bank {

    private String name;
    private ArrayList<Customer> customers;

  
    public Bank(String name) {
        this.name = name;
        this.customers = new ArrayList<Customer>();
    }

  
    public String getName() {
        return name;
    }

    
    public void addCustomer(Customer customer) {
       
        for (Customer c : customers) {
            if (c.getName().equalsIgnoreCase(customer.getName())) {
                System.out.println("Customer '" + customer.getName()
                        + "' is already registered at " + name + ".");
                return;
            }
        }
        customers.add(customer);
        System.out.println("Customer '" + customer.getName()
                + "' successfully added to " + name + ".");
    }

    
    public void addTransaction(String customerName, Double amount) {
        for (Customer c : customers) {
            if (c.getName().equalsIgnoreCase(customerName)) {
                c.addTransaction(amount);
                System.out.println("Transaction of $" + String.format("%.2f", amount)
                        + " added for " + customerName + ".");
                return;
            }
        }
        System.out.println("Error: Customer '" + customerName + "' not found.");
    }

    
    public void printStatement(String customerName) {
        for (Customer c : customers) {
            if (c.getName().equalsIgnoreCase(customerName)) {

                System.out.println("============================================");
                System.out.println("  Bank:     " + name);
                System.out.println("  Customer: " + c.getName());
                System.out.println("--------------------------------------------");
                System.out.printf("  %-15s %s%n", "Type", "Amount");
                System.out.println("--------------------------------------------");

                double balance = 0;

               
                for (Double transaction : c.getTransactions()) {
                    double amount = transaction;
                    balance += amount;

                    if (amount >= 0) {
                        System.out.printf("  %-15s $%.2f%n", "Credit", amount);
                    } else {
                        System.out.printf("  %-15s $%.2f%n", "Debit", amount);
                    }
                }

                System.out.println("--------------------------------------------");
                System.out.printf("  %-15s $%.2f%n", "Balance", balance);
                System.out.println("============================================");
                return;
            }
        }
        System.out.println("Error: Customer '" + customerName + "' not found.");
    }

    
    public void printAllStatements() {
        System.out.println("\n=== Full Bank Report: " + name + " ===\n");
        for (Customer c : customers) {
            printStatement(c.getName());
            System.out.println();
        }
    }
}
