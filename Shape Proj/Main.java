public class Main {

    public static void main(String[] args) {

        // 1. Demonstrate exception handling (Triangle test)
        try {
            Triangle t1 = new Triangle(3, 4, 10, "red", true); // invalid
        } catch (InvalidShapeException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        System.out.println("\n--- Creating valid shapes ---");

        try {
            Shape c1 = new Circle(5, "blue", true);
            Shape r1 = new Rectangle(4, 6, "green", false);
            Shape t2 = new Triangle(3, 4, 5, "yellow", true);

            Shape[] shapes = {c1, r1, t2};

            printAreas(shapes);

            System.out.println("\nLargest Shape:");
            System.out.println(largest(shapes));

        } catch (InvalidShapeException e) {
            System.out.println("Error creating shape: " + e.getMessage());
        }
    }

    // 2. Print areas using polymorphism
    public static void printAreas(Shape[] shapes) {
        for (Shape s : shapes) {
            System.out.println(s + " -> Area: " + s.getArea());
        }
    }

    // 3. Find largest shape
    public static Shape largest(Shape[] shapes) {
        Shape max = shapes[0];

        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i].getArea() > max.getArea()) {
                max = shapes[i];
            }
        }

        return max;
    }
}