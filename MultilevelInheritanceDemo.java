// Parent class
class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

// Child class of Animal
class Mammal extends Animal {
    void sleep() {
        System.out.println("Mammal is sleeping");
    }
}

// Child class of Mammal
class Dog extends Mammal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

// Main class to test multilevel inheritance
public class MultilevelInheritanceDemo {
    public static void main(String[] args) {
        Dog d = new Dog();

        // Calling method from Animal class
        d.eat();

        // Calling method from Mammal class
        d.sleep();

        // Calling method from Dog class
        d.bark();
    }
}
