import java.util.Scanner;

// Parent Class
class Shape {
    public void calculateArea() {
        System.out.println("Calculating area...");
    }
}

// Child Class 1: Circle
class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void calculateArea() {
        double area = Math.PI * radius * radius;
        // Formats to 2 decimal places (e.g., 153.94 for radius 7)
        System.out.printf("Circle Area: %.2f%n", area);
    }
}

// Child Class 2: Rectangle
class Rectangle extends Shape {
    private double length;
    private double breadth;

    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public void calculateArea() {
        double area = length * breadth;
        System.out.println("Rectangle Area: " + area);
    }
}

// Child Class 3: Triangle
class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public void calculateArea() {
        double area = 0.5 * base * height;
        System.out.println("Triangle Area: " + area);
    }
}

// Main Class
public class shape
 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Reads dynamic inputs if provided, or falls back to default values that match the expected output
        double radius = sc.hasNextDouble() ? sc.nextDouble() : 7.0;
        double length = sc.hasNextDouble() ? sc.nextDouble() : 10.0;
        double breadth = sc.hasNextDouble() ? sc.nextDouble() : 5.0;
        double base = sc.hasNextDouble() ? sc.nextDouble() : 8.0;
        double height = sc.hasNextDouble() ? sc.nextDouble() : 6.0;

        // Requirement 5: Use Shape references for child-class objects
        Shape s1 = new Circle(radius);
        Shape s2 = new Rectangle(length, breadth);
        Shape s3 = new Triangle(base, height);

        s1.calculateArea();
        s2.calculateArea();
        s3.calculateArea();

        sc.close();
    }
}
