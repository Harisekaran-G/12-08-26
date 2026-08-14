abstract class Product {

    int productId;
    String productName;
    double price;

    Product(int id, String name, double price) {
        this.productId = id;
        this.productName = name;
        this.price = price;
    }

    abstract double calculateDiscount();

    void display() {
        double discount = calculateDiscount();
        double finalPrice = price - discount;

        System.out.println("Product: " + productName);
        System.out.println("Price: Rs." + price);
        System.out.println("Discount: Rs." + discount);
        System.out.println("Final Price: Rs." + finalPrice);
    }
}

class Electronics extends Product {

    Electronics(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return price * 0.10;
    }
}

class Clothing extends Product {

    Clothing(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return price * 0.20;
    }
}

class Grocery extends Product {

    Grocery(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    double calculateDiscount() {
        return price * 0.05;
    }
}

public class q11 {
    public static void main(String[] args) {

        Product p;

        p = new Electronics(101, "Laptop", 50000);
        p.display();

        System.out.println();

        p = new Clothing(102, "Shirt", 2000);
        p.display();

        System.out.println();

        p = new Grocery(103, "Rice", 1000);
        p.display();
    }
}