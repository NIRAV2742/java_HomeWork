// Parent class
class Animal {
    // Method to be overridden
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Child class
class Dog extends Animal {
    // Overriding method
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Main class to test method overriding
public class MethodOverridingDemo {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.sound();  // Calls Animal's sound()

        Dog d = new Dog();
        d.sound();  // Calls Dog's overridden sound()

        // Polymorphism example
        Animal a2 = new Dog();
        a2.sound(); // Calls Dog's overridden method due to runtime polymorphism
    }
}
