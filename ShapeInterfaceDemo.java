// Interface
interface Shape {
    void area();  // Abstract method
}

// Class Circle implements Shape
class Circle implements Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void area() {
        double area = Math.PI * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}

// Class Rectangle implements Shape
class Rectangle implements Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public void area() {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
}

// Main class to test interface implementation
public class ShapeInterfaceDemo {
    public static void main(String[] args) {
        Shape s1 = new Circle(5);
        Shape s2 = new Rectangle(10, 20);

        s1.area();  // Calls Circle's area
        s2.area();  // Calls Rectangle's area
    }
}
