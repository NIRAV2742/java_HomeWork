// Interface
interface Vehicle {
    void start();  // Abstract method
}

// Class Car implements Vehicle
class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car is starting with a key");
    }
}

// Class Bike implements Vehicle
class Bike implements Vehicle {
    @Override
    public void start() {
        System.out.println("Bike is starting with a kick");
    }
}

// Main class to test interface implementation
public class VehicleDemo {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        v1.start();  // Calls Car's start
        v2.start();  // Calls Bike's start
    }
}
