class Room {
    // Attributes
    double length;
    double breadth;
    double area;

    // Constructor to initialize length and breadth
    Room(double l, double b) {
        length = l;
        breadth = b;
        area = length * breadth;  // Calculate area
    }

    // Method to display room details
    void displayDetails() {
        System.out.println("Room Details:");
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + area);
    }

    // Main method to test the class
    public static void main(String[] args) {
        // Create a Room object
        Room myRoom = new Room(10.5, 12.0);

        // Display details
        myRoom.displayDetails();
    }
}
