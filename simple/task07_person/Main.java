public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simple Task 07: Person ===");
        Person p1 = new Person("Алексей", 25);
        Person p2 = new Person("Мария", 30);

        p1.sayHello();
        p2.sayHello();

        try {
            new Person("Олег", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка граничного случая: " + e.getMessage());
        }
    }
}
