
import java.util.ArrayList;

abstract class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    // Abstract method
    abstract double area();
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    double area() {
        return length * width;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        super("Triangle");
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeCalculator {
    public static void main(String[] args) {

        // Store all shapes in one collection
        ArrayList<Shape> shapes = new ArrayList<>();

        shapes.add(new Circle(5));
        shapes.add(new Rectangle(10, 6));
        shapes.add(new Triangle(8, 5));

        double largestArea = 0;
        Shape largestShape = null;

        System.out.println("--- Shape Areas ---");

        // Print each shape area without type checking
        for (Shape s : shapes) {
            System.out.println(s.name + " Area: " + s.area());

            if (s.area() > largestArea) {
                largestArea = s.area();
                largestShape = s;
            }
        }

        System.out.println("\n--- Largest Shape ---");
        System.out.println("Shape: " + largestShape.name);
        System.out.println("Largest Area: " + largestArea);
    }
}
