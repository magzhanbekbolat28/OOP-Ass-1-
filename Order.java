package shop;

public class Order {

    private int id;
    private double total;
    private boolean paid;

    public Order() {
        this.id = 0;
        this.total = 0;
        this.paid = false;
    }

    public Order(int id, double total, boolean paid) {
        this.id = id;
        this.total = total;
        this.paid = paid;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public String getStatus() {
        if (paid) {
            return "PAID";
        }
        return "NOT PAID";
    }

    public void pay() {
        paid = true;
    }

    public void printInfo() {
        System.out.println("Order #" + id + ", total: " + total + ", " + getStatus());
    }
}
