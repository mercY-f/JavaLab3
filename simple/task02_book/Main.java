public class Main {
    public static void main(String[] args) {
        System.out.println("=== Simple Task 02: Book ===");
        Book b1 = new Book("Преступление и наказание", "Ф. М. Достоевский", 1866);
        Book b2 = new Book("Чистый код", "Роберт Мартин", 2008);

        b1.printInfo();
        b2.printInfo();

        b2.setYear(2019);
        System.out.println("После обновления года переиздания:");
        b2.printInfo();

        try {
            new Book("Тест", "Автор", -100);
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка граничного случая (год): " + e.getMessage());
        }
    }
}
