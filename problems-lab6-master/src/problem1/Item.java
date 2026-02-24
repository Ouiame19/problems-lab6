package problem1;


public class Item {
    private String name;
    private double price;
    private int quantity;

    
    public Item(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    
    @Override
    public String toString() {
        return String.format("%-20s $%6.2f   quantity: %d", name, price, quantity);
    }
}