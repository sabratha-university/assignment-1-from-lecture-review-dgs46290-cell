
public class Main {
    public static void main(String[] args) {
        Circle c1 = new Circle(15, "Red", 1, 0);

        System.out.println(c1);
        System.out.println("Area: " + c1.getArea());
        System.out.println("Perimeter: " + c1.getPerimeter());

        c1.move(2, 3);
        c1.resize(2.5);

        System.out.println("\nAfter moving and resizing:");
        System.out.println(c1);
    }
}
