// Parent class
class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

// Child class Dog inherits Animal
class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

// Child class Cat inherits Animal
class Cat extends Animal {
    void meow() {
        System.out.println("Cat is meowing");
    }
}

// Main class to test hierarchical inheritance
public class HierarchicalInheritanceDemo {
    public static void main(String[] args) {
        // Dog object
        Dog dog = new Dog();
        dog.eat();   // Inherited from Animal
        dog.bark();  // Dog's own method

        System.out.println(); // Just for separation

        // Cat object
        Cat cat = new Cat();
        cat.eat();   // Inherited from Animal
        cat.meow();  // Cat's own method
    }
}
