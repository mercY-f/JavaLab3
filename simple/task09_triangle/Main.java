public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simple Task 09: Triangle ===");
        System.out.println("Существует ли (3, 4, 5): " + Triangle.exists(3, 4, 5));
        System.out.println("Существует ли (1, 2, 10): " + Triangle.exists(1, 2, 10));

        Triangle t = new Triangle(3.0, 4.0, 5.0);
        t.printInfo();

        try {
            new Triangle(1.0, 2.0, 3.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка вырожденного треугольника: " + e.getMessage());
        }
    }
}
