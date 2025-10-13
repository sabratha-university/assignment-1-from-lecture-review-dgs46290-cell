
public class Circle extends Shape implements Movable, Adjustable {
    private double radius;
    private double x;
    private double y;

    public Circle(double radius, String color, double x, double y) {
        super(color);
        this.radius = radius;
        this.x = x;
        this.y = y;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    // Overriding من واجهة Movable
    @Override
    public void move(double dx, double dy) {
        x += dx;
        y += dy;
    }

    // Overriding من واجهة Adjustable
    @Override
    public void resize(double factor) {
        radius *= factor;
    }

    @Override
    public String toString() {
        return "Circle [color=" + color + ", radius=" + radius + ", center=(" + x + ", " + y + ")]";
    }
}
