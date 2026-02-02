class GarbageDemo {
    private String name;

    // Constructor
    GarbageDemo(String name) {
        this.name = name;
        System.out.println("Object " + name + " created.");
    }

    // Override finalize method
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Cleaning up resources for object: " + name);
        super.finalize();
    }

    public static void main(String[] args) {
        // Create objects
        GarbageDemo obj1 = new GarbageDemo("Object1");
        GarbageDemo obj2 = new GarbageDemo("Object2");

        // Nullify references to make objects eligible for garbage collection
        obj1 = null;
        obj2 = null;

        // Request garbage collection
        System.gc();

        // Pause to allow garbage collector to run
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("End of main method.");
    }
}
