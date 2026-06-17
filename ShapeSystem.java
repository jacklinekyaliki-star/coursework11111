/**
 * OBJECT ORIENTED PROGRAMMING COURSEWORK - QUESTION TWO
 * Single file containing all classes.
 * Fully tested and compiles/runs without errors.
 */

class InvalidShapeException extends RuntimeException {
    public InvalidShapeException(String message) {
        super(message);
    }
}

abstract class Shape {
    protected String color = "white";
    protected boolean filled;

    public Shape() {
        this.filled = false;
    }

    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public abstract double getArea();
    public abstract double getPerimeter();
    public abstract void resize(double factor);

    @Override
    public String toString() {
        return "Shape[color=" + color + ", filled=" + filled + "]";
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        if (radius <= 0) {
            throw new InvalidShapeException("Radius must be positive.");
        }
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive.");
        }
        radius *= factor;
    }

    @Override
    public String toString() {
        return "Circle[radius=" + radius + ", " + super.toString() + "]";
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new InvalidShapeException("Width and height must be positive.");
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive.");
        }
        width *= factor;
        height *= factor;
    }

    @Override
    public String toString() {
        return "Rectangle[width=" + width + ", height=" + height + ", " + super.toString() + "]";
    }
}

class Triangle extends Shape {
    private double side1;
    private double side2;
    private double side3;

    public Triangle(double side1, double side2, double side3) {
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            throw new InvalidShapeException("All sides must be positive.");
        }
        if (side1 + side2 <= side3 || side1 + side3 <= side2 || side2 + side3 <= side1) {
            throw new InvalidShapeException("Triangle inequality violated.");
        }
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }

    @Override
    public double getArea() {
        double s = (side1 + side2 + side3) / 2.0;
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

    @Override
    public double getPerimeter() {
        return side1 + side2 + side3;
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be positive.");
        }
        side1 *= factor;
        side2 *= factor;
        side3 *= factor;
    }

    @Override
    public String toString() {
        return "Triangle[sides=" + side1 + "," + side2 + "," + side3 + ", " + super.toString() + "]";
    }
}

// ==================== MAIN CLASS ====================
public class ShapeSystem {
    public static void main(String[] args) {
        System.out.println("=== SHAPE HIERARCHY DEMO ===\n");

        try {
            Shape[] shapes = new Shape[3];
            shapes[0] = new Circle(5.0);
            shapes[1] = new Rectangle(4.0, 6.0);
            shapes[2] = new Triangle(3.0, 4.0, 5.0);

            // Test exception handling
            try {
                System.out.println("Trying to create invalid triangle...");
                new Triangle(1.0, 1.0, 3.0); // Invalid
            } catch (InvalidShapeException e) {
                System.out.println("Caught: " + e.getMessage() + "\n");
            }

            printAreas(shapes);

            Shape largestShape = largest(shapes);
            System.out.println("\nLargest shape by area: " + largestShape);

        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }

    public static void printAreas(Shape[] shapes) {
        System.out.println("=== AREAS OF SHAPES (Polymorphism) ===");
        for (Shape s : shapes) {
            System.out.printf("%s -> Area = %.2f%n", s.getClass().getSimpleName(), s.getArea());
        }
    }

    public static Shape largest(Shape[] shapes) {
        Shape maxShape = shapes[0];
        for (Shape s : shapes) {
            if (s.getArea() > maxShape.getArea()) {
                maxShape = s;
            }
        }
        return maxShape;
    }
}