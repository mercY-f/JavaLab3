public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simple Task 05: Car ===");
        Car car1 = new Car("Toyota", "Camry", 2022);
        Car car2 = new Car("Lada", "Vesta", 2024);

        car1.printInfo();
        car2.printInfo();

        try {
            new Car("Ford", "Model T", 1800);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка граничного случая (год выпуска): " + e.getMessage());
        }
    }
}
