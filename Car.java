class Car {
    // Attributes
    private String brand;
    private String model;
    private int year;

    // Constructor
    Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Setter methods
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // Method to display complete information
    public void displayInfo() {
        System.out.println("Car Details:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }

    // Main method to test the class
    public static void main(String[] args) {
        // Create a Car object
        Car myCar = new Car("Toyota", "Corolla", 2022);

        // Display initial information
        myCar.displayInfo();

        System.out.println("\nUpdating car details...");

        // Update using setter methods
        myCar.setBrand("Honda");
        myCar.setModel("Civic");
        myCar.setYear(2023);

        // Display updated information
        myCar.displayInfo();
    }
}
