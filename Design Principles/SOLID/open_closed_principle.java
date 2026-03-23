// Open/Closed Principle
// Open for Extension, Closed for Modification

// Bad Code
class Shape {
    private String type;

    public double calculateArea() {
        if (type.equals("circle")) {
            // Circle area calculation
        } else if (type.equals("rectangle")) {
            // Rectangle area calculation
        }

        // Adding a triangle requires modifying this method
    }
}


// Good Code

abstract class Shape {
    abstract double calculateArea();
    // We can also use an interface instead of an abstract class
}

class Circle extends Shape {
    private double radius;

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    @Override
    public double calculateArea() {
        return width * height;
    }
}

// Adding a new shape without modifying existing code
class Triangle extends Shape {
    private double base;
    private double height;

    @Override
    public double calculateArea() {
        return 0.5 * base * height;
    }
}