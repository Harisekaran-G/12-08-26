abstract class Vehicle {

    abstract void start();

    void stop() {
        System.out.println("Vehicle stopped");
    }
}

class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}

class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike starts with a self-start button");
    }
}

class Bus extends Vehicle {

    @Override
    void start() {
        System.out.println("Bus starts with an ignition system");
    }
}

public class q3 {
    public static void main(String[] args) {

        Vehicle car = new Car();
        Vehicle bike = new Bike();
        Vehicle bus = new Bus();

        car.start();
        car.stop();

        bike.start();
        bike.stop();

        bus.start();
        bus.stop();
    }
}