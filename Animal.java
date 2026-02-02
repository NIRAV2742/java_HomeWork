// Parent class
class Animal {
    // Method of parent class
    void eat() {
        System.out.println("Animal is eating");
    }
}

// Child class inheriting Animal
class Dog extends Animal {
    // Method of child class
    void bark() {
        System.out.println("Dog is barking");
    }
}

// Main class to test
public class SingleInheritanceDemo {
    public static void main(String[] args) {
        Dog d = new Dog();

        // Access parent class method
        d.eat();

        // Access child class method
        d.bark();
    }
}
