class Demo {

    // Instance Initialization Block (IIB)
    {
        System.out.println("Instance Initialization Block executed");
    }

    // Constructor
    Demo() {
        System.out.println("Constructor executed");
    }

    public static void main(String[] args) {
        System.out.println("Creating first object:");
        Demo obj1 = new Demo();

        System.out.println("\nCreating second object:");
        Demo obj2 = new Demo();
    }
}
