abstract class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }

    abstract void sound();
}
class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog says: Woof");
    }
}
class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat says: Meow");
    }
}
public class q1 {
    public static void main(String[] args) {

        Animal d = new Dog();
        Animal c = new Cat();

        d.eat();
        d.sound();

        c.eat();
        c.sound();
    }
}