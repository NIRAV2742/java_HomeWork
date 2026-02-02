class Counter {
    // Static variable shared by all objects
    static int count = 0;

    // Non-static variable unique to each object
    int number;

    // Constructor
    Counter(int number) {
        this.number = number;
        count++;  // Increment static count
        display();
    }

    // Method to display number and count
    void display() {
        System.out.println("Number = " + number + ", Count = " + count);
    }

    public static void main(String[] args) {
        // Create multiple Counter objects
        Counter c1 = new Counter(10);
        Counter c2 = new Counter(20);
        Counter c3 = new Counter(30);
    }
}
