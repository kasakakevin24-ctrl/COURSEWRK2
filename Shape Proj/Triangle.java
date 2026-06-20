public class Triangle extends Shape {

    private double a, b, c;

    public Triangle(double a, double b, double c, String color, boolean filled)
            throws InvalidShapeException {

        super(color, filled);

        if (a <= 0 || b <= 0 || c <= 0) {
            throw new InvalidShapeException("Sides must be greater than 0");
        }

        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new InvalidShapeException("Triangle inequality violated");
        }

        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double getArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double getPerimeter() {
        return a + b + c;
    }

    @Override
    public void resize(double factor) {

        if (factor <= 0) {
            throw new RuntimeException("Resize factor must be greater than 0");
        }

        a *= factor;
        b *= factor;
        c *= factor;
    }

    @Override
    public String toString() {
        return "Triangle [a=" + a + ", b=" + b + ", c=" + c + ", " + super.toString() + "]";
    }
}