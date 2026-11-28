public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simple Task 03: Circle ===");
        Circle c = new Circle(5.0);
        c.printInfo();

        c.setRadius(2.5);
        c.printInfo();

        try {
            new Circle(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка граничного случая (нулевой радиус): " + e.getMessage());
        }

        try {
            new Circle(Double.NaN);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка граничного случая (NaN): " + e.getMessage());
        }
    }
}
