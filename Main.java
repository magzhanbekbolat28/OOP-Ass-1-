package shop;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Product empty = new Product();
        Product phone = new Product("Phone", 300000, 5);
        Product laptop = new Product("Laptop", 500000, 2);
        Product mouse = new Product("Mouse", 5000, 20);
        Order order = new Order(1, 100000, false);
        empty.printInfo();
        phone.printInfo();

        Customer customer = new Customer();
        System.out.print("Enter name: ");
        customer.setName(scanner.nextLine());
        System.out.print("Enter age: ");
        customer.setAge(scanner.nextInt());
        System.out.print("Enter balance: ");
        customer.setBalance(scanner.nextDouble());
        customer.printInfo();

        System.out.println("\nBefore: " + phone.getPrice());
        phone.setPrice(280000);
        phone.setPrice(-10);
        System.out.println("After: " + phone.getPrice());

        System.out.println("\nValue of phones: " + phone.getTotalValue());
        phone.sell(2);
        System.out.println("Phones left: " + phone.getQuantity());

        customer.addMoney(100000);
        System.out.println("Can afford order? " + customer.canAfford(order.getTotal()));
        System.out.println("Status: " + order.getStatus());
        order.pay();
        System.out.println("Status: " + order.getStatus());

        System.out.println("\nAll products:");
        Product[] products = {phone, laptop, mouse};
        for (Product p : products) {
            p.printInfo();
        }

        System.out.println("\nProducts created: " + Product.getTotalProducts());
    }
}
