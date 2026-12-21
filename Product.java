package shop;

public class Product {
    private static int totalProducts = 0;

    private String name;
    private double price;
    private int quantity;

    public Product() {
        this.name = "No name";
        this.price = 1;
        this.quantity = 0;
        totalProducts++;
    }

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        totalProducts++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Price must be positive!");
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalValue() {
        return price * quantity;
    }

    public void sell(int amount) {
        if (amount > 0 && amount <= quantity) {
            quantity = quantity - amount;
        } else {
            System.out.println("Not enough " + name + " in stock!");
        }
    }

    public static int getTotalProducts() {
        return totalProducts;
    }

    public void printInfo() {
        System.out.println(name + ", price: " + price + ", quantity: " + quantity);
    }
}
