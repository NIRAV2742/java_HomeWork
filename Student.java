class Student {
    String name;
    int age;

    // No-argument constructor
    Student() {
        this.name = "Unknown";
        this.age = 0;
        display();
    }

    // Constructor with name only
    Student(String name) {
        this.name = name;
        this.age = 0;
        display();
    }

    // Constructor with name and age
    Student(String name, int age) {
        this.name = name;
        this.age = age;
        display();
    }

    // Method to display student details
    void display() {
        System.out.println("Student Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        // Using different constructors
        Student s1 = new Student();              // No args
        Student s2 = new Student("Alice");       // Name only
        Student s3 = new Student("Bob", 20);     // Name and age
    }
}
