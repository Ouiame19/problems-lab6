package problem2;


public class Main {

    public static void main(String[] args) {

       
        Bank bank = new Bank("First National Bank");

        Customer alice = new Customer("Alice");
        Customer bob   = new Customer("Bob");
        Customer carol = new Customer("Carol");

        System.out.println("--- Adding Customers ---");
        bank.addCustomer(alice);
        bank.addCustomer(bob);
        bank.addCustomer(carol);

        System.out.println("\n--- Attempting to Add Duplicate Customer ---");
        bank.addCustomer(new Customer("Alice")); 

      
        System.out.println("\n--- Adding Transactions for Alice ---");
        bank.addTransaction("Alice",  1500.00);  
        bank.addTransaction("Alice",  -200.50);  
        bank.addTransaction("Alice",   300.00);  
        bank.addTransaction("Alice", -1000.00);  

        System.out.println("\n--- Adding Transactions for Bob ---");
        bank.addTransaction("Bob",  5000.00);   
        bank.addTransaction("Bob",  -450.75);   
        bank.addTransaction("Bob",  -120.00);   

        System.out.println("\n--- Adding Transactions for Carol ---");
        bank.addTransaction("Carol", 2000.00);  
        bank.addTransaction("Carol",  -50.00);  

        System.out.println("\n--- Adding Transaction for Unknown Customer ---");
        bank.addTransaction("Dave", 999.99);    

        System.out.println("\n--- Individual Statement for Bob ---");
        bank.printStatement("Bob");

        bank.printAllStatements();
    }
}
