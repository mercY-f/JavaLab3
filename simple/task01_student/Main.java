public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simple Task 01: Student ===");
        Student s1 = new Student("Иван Петров", 20, "ИС-21");
        Student s2 = new Student("Анна Смирнова", 19, "ПИ-22");

        s1.printInfo();
        s2.printInfo();

        s1.setAge(21);
        s1.setGroup("ИС-31");
        System.out.println("После обновления данных:");
        s1.printInfo();

        try {
            new Student("   ", 20, "ИС-21");
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка граничного случая (пустое имя): " + e.getMessage());
        }

        try {
            s2.setAge(10);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка граничного случая (возраст): " + e.getMessage());
        }
    }
}
