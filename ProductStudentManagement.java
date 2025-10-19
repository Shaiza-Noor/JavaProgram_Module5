import java.util.Scanner;
// Product class
class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
// Product View
    public void view() {
        String displayName = (name == null) ? "N/A" : name;
        System.out.println("\n--- Product Details ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + displayName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }
// Product Update
    public void update(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        System.out.println("\nProduct added/updated successfully!");
    }
//Product Remove
    public void remove() {
        this.id = 0;
        this.name = null;
        this.price = 0;
        this.quantity = 0;
        System.out.println("\nProduct removed successfully!");
    }
}
// Student class
class Student {
    private int rollNumber;
    private String name;
    private String grade;
    private String course;

    public Student(int rollNumber, String name, String grade, String course) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.grade = grade;
        this.course = course;
    }
//Student Data
    public void view() {
        String displayName = (name == null) ? "N/A" : name;
        String displayGrade = (grade == null) ? "N/A" : grade;
        String displayCourse = (course == null) ? "N/A" : course;

        System.out.println("\n--- Student Details ---");
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Name: " + displayName);
        System.out.println("Grade: " + displayGrade);
        System.out.println("Course: " + displayCourse);
    }

    public void update(int rollNumber, String name, String grade, String course) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.grade = grade;
        this.course = course;
        System.out.println("\nStudent record updated successfully!");
    }

    public void remove() {
        this.rollNumber = 0;
        this.name = null;
        this.grade = null;
        this.course = null;
        System.out.println("\nStudent record removed successfully!");
    }
}

// Main class
public class ProductStudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Product product = new Product(101, "Laptop", 50000, 10);
        Student student = new Student(1, "Ali Khan", "A", "Computer Science");

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Manage Product");
            System.out.println("2. Manage Student");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int mainChoice = sc.nextInt();
            sc.nextLine();

            switch (mainChoice) {
                case 1: // Product Management
                    while (true) {
                        System.out.println("\n--- Product Management ---");
                        System.out.println("1. View Product");
                        System.out.println("2. Add/Update Product");
                        System.out.println("3. Remove Product");
                        System.out.println("4. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        int pChoice = sc.nextInt();
                        sc.nextLine();

                        switch (pChoice) {
                            case 1:
                                product.view();
                                break;
                            case 2:
                                System.out.print("Enter product ID: ");
                                int id = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Enter product name: ");
                                String name = sc.nextLine();
                                System.out.print("Enter product price: ");
                                double price = sc.nextDouble();
                                System.out.print("Enter quantity: ");
                                int qty = sc.nextInt();
                                product.update(id, name, price, qty);
                                break;
                            case 3:
                                product.remove();
                                break;
                            case 4:
                                break;
                            default:
                                System.out.println("Invalid choice!");
                        }
                        if (pChoice == 4) break;
                    }
                    break;

                case 2: // Student Management
                    while (true) {
                        System.out.println("\n--- Student Management ---");
                        System.out.println("1. View Student");
                        System.out.println("2. Add/Update Student");
                        System.out.println("3. Remove Student");
                        System.out.println("4. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        int sChoice = sc.nextInt();
                        sc.nextLine();

                        switch (sChoice) {
                            case 1:
                                student.view();
                                break;
                            case 2:
                                System.out.print("Enter Roll Number: ");
                                int roll = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Enter Name: ");
                                String sName = sc.nextLine();
                                System.out.print("Enter Grade: ");
                                String grade = sc.nextLine();
                                System.out.print("Enter Course: ");
                                String course = sc.nextLine();
                                student.update(roll, sName, grade, course);
                                break;
                            case 3:
                                student.remove();
                                break;
                            case 4:
                                break;
                            default:
                                System.out.println("Invalid choice!");
                        }
                        if (sChoice == 4) break;
                    }
                    break;

                case 3:
                    System.out.println("Exiting program...");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
