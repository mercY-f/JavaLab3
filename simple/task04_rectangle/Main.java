public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simple Task 04: Rectangle ===");
        Rectangle r = new Rectangle(4.0, 6.5);
        r.printInfo();

        r.setWidth(10.0);
        r.printInfo();

        try {
            new Rectangle(-3.0, 5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка граничного случая (отрицательная сторона): " + e.getMessage());
        }
    }
}
