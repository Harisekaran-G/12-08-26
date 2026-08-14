public abstract class Order {

    int orderId;
    String customerName;
    double amount;

    Order(int orderId, String customerName, double amount) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.amount = amount;
    }

    abstract double calculateDeliveryCharge();

    void displayBill() {
        double total = amount + calculateDeliveryCharge();

        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("Food Amount: Rs." + amount);
        System.out.println("Delivery Charge: Rs." + calculateDeliveryCharge());
        System.out.println("Total Bill: Rs." + total);
    }
}

class NormalDelivery extends Order {

    NormalDelivery(int id, String name, double amount) {
        super(id, name, amount);
    }

    @Override
    double calculateDeliveryCharge() {
        return 40;
    }
}

class ExpressDelivery extends Order {

    ExpressDelivery(int id, String name, double amount) {
        super(id, name, amount);
    }

    @Override
    double calculateDeliveryCharge() {
        return 100;
    }
}

public class q7 {
    public static void main(String[] args) {

        Order o1 = new NormalDelivery(1, "Mario", 500);
        Order o2 = new ExpressDelivery(2, "Kumar", 500);

        o1.displayBill();
        System.out.println();

        o2.displayBill();
    }
} {
    
}
