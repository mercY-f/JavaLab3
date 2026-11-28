import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Complex Task 04: Library ===");
        Library library = new Library("Университетская библиотека");
        library.addBook(new Book("Алгоритмы и структуры данных", "Н. Вирт", 1976));
        library.addBook(new Book("Effective Java", "Joshua Bloch", 2018));
        library.addBook(new Book("Java. Полное руководство", "Герберт Шилдт", 2022));

        library.printAllBooks();

        System.out.println("Поиск по слову 'java':");
        List<Book> found = library.findByTitle("java");
        for (Book b : found) {
            System.out.println("  Найдено: " + b);
        }

        System.out.println("Поиск по слову 'квантовый': найдено " + library.findByTitle("квантовый").size());
    }
}
