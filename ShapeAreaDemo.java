// Parent class
class Shape {
    // Method to be overridden
    void area() {
        System.out.println("Area of shape");
    }
}

// Child class Circle
class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void area() {
        double area = Math.PI * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

// Child class Rectangle
class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    void area() {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
}

// Main class to test overriding
public class ShapeAreaDemo {
    public static void main(String[] args) {
        // Circle object
        Circle c = new Circle(5);
        c.area();

        // Rectangle object
        Rectangle r = new Rectangle(10, 20);
        r.area();

        // Polymorphism example
        Shape s1 = new Circle(7);
        Shape s2 = new Rectangle(4, 8);

        System.out.println("\nPolymorphism Example:");
        s1.area();  // Calls Circle's area()
        s2.area();  // Calls Rectangle's area()
    }
}
