public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simple Task 08: Point ===");
        Point p1 = new Point(0.0, 0.0);
        Point p2 = new Point(3.0, 4.0);

        System.out.printf("Расстояние от %s до %s = %.2f%n", p1, p2, p1.distanceTo(p2));
        System.out.printf("Расстояние от %s до самой себя = %.2f%n", p1, p1.distanceTo(p1));

        try {
            p1.distanceTo(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка граничного случая (null): " + e.getMessage());
        }
    }
}
