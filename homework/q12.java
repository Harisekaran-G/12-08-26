abstract class Ride {

    int rideId;
    String driverName;
    double distance;

    Ride(int id, String driver, double distance) {
        this.rideId = id;
        this.driverName = driver;
        this.distance = distance;
    }

    abstract double calculateFare();

    void display() {
        System.out.println("Ride ID: " + rideId);
        System.out.println("Driver: " + driverName);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Fare: Rs." + calculateFare());
    }
}

class Bike extends Ride {

    Bike(int id, String driver, double distance) {
        super(id, driver, distance);
    }

    @Override
    double calculateFare() {
        return distance * 10;
    }
}

class Auto extends Ride {

    Auto(int id, String driver, double distance) {
        super(id, driver, distance);
    }

    @Override
    double calculateFare() {
        return distance * 15;
    }
}

class Car extends Ride {

    Car(int id, String driver, double distance) {
        super(id, driver, distance);
    }

    @Override
    double calculateFare() {
        return distance * 20;
    }
}

public class q12 {
    public static void main(String[] args) {

        Ride r;

        r = new Bike(101, "Arun", 10);
        r.display();

        System.out.println();

        r = new Auto(102, "Kumar", 10);
        r.display();

        System.out.println();

        r = new Car(103, "Rahul", 10);
        r.display();
    }
}