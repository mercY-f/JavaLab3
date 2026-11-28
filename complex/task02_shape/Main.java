import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Complex Task 02: Shape Polymorphism ===");
        List<Shape> shapes = List.of(
            new Circle(3.0),
            new Rectangle(4.0, 5.0),
            new Triangle(3.0, 4.0, 5.0)
        );

        double totalArea = 0;
        for (Shape shape : shapes) {
            double area = shape.getArea();
            totalArea += area;
            System.out.printf("%s -> площадь = %.2f%n", shape.getName(), area);
        }
        System.out.printf("Суммарная площадь фигур: %.2f%n", totalArea);
    }
}
