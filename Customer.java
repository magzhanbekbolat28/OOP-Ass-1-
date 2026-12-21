package shop;

public class Customer {

    private String name;
    private int age;
    private double balance;

    public Customer() {
        this.name = "Guest";
        this.age = 18;
        this.balance = 0;
    }

    public Customer(String name, int age, double balance) {
        this.name = name;
        this.age = age;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative!");
        }
    }

    public boolean canAfford(double price) {
        return balance >= price;
    }

    public void addMoney(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    public void printInfo() {
        System.out.println(name + ", age: " + age + ", balance: " + balance);
    }
}
