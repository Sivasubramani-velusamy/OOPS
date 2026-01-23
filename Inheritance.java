// ================= ABSTRACT PARENT CLASS =================
abstract class Animal {

    String name;

    // Constructor
    Animal(String name) {
        this.name = name;
        System.out.println("Animal constructor called");
    }

    // Abstract method (must be overridden)
    abstract void sound();

    // Concrete method
    void eat() {
        System.out.println(name + " is eating");
    }
}

// ================= CHILD CLASS 1 =================
class Dog extends Animal {

    Dog(String name) {
        super(name); // calling parent constructor
        System.out.println("Dog constructor called");
    }

    // Method overriding
    @Override
    void sound() {
        System.out.println(name + " barks");
    }

    void guard() {
        System.out.println(name + " is guarding");
    }
}

// ================= CHILD CLASS 2 =================
class Cat extends Animal {

    Cat(String name) {
        super(name);
        System.out.println("Cat constructor called");
    }

    // Method overriding
    @Override
    void sound() {
        System.out.println(name + " meows");
    }
}

// ================= MULTILEVEL INHERITANCE =================
class Puppy extends Dog {

    Puppy(String name) {
        super(name);
        System.out.println("Puppy constructor called");
    }

    void play() {
        System.out.println(name + " is playing");
    }
}

public class Inheritance{

    public static void main(String[] args) {

        System.out.println("----- Runtime Polymorphism -----");
        Animal a;

        a = new Dog("Buddy");
        a.sound();   // Dog implementation
        a.eat();

        System.out.println();

        a = new Cat("Kitty");
        a.sound();   // Cat implementation
        a.eat();

        System.out.println("\n----- Multilevel Inheritance -----");
        Puppy p = new Puppy("Tommy");
        p.sound();   // from Dog
        p.eat();     // from Animal
        p.guard();  // from Dog
        p.play();   // from Puppy
    }
}
