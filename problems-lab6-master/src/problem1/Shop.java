package problem1;



import java.util.ArrayList;
import java.util.Scanner;

public class Shop {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        ArrayList<Item> cart = new ArrayList<Item>();

        String keepShopping = "y";

        while (keepShopping.equals("y")) {
            System.out.print("Enter the name of the item: ");
            String name = scan.next();

            System.out.print("Enter the price of the item: ");
            double price = scan.nextDouble();

            System.out.print("Enter the quantity: ");
            int quantity = scan.nextInt();

       
            Item newItem = new Item(name, price, quantity);
            cart.add(newItem);

         
            System.out.println("\n========== Your Cart ===================");
            System.out.printf("%-20s %-10s %-10s%n", "Item", "Price", "Quantity");
            System.out.println("------------------------------------------");

            double total = 0;

            for (Item item : cart) {
                System.out.println(item);                               
                total += item.getPrice() * item.getQuantity();
            }

            System.out.println("-------------------------------------------");
            System.out.printf("Total: $%.2f%n", total);              
            System.out.println("===========================================\n");

            System.out.print("Continue shopping? (y/n): ");
            keepShopping = scan.next();
        }

        System.out.println("\nThank you for shopping!");
    }
}