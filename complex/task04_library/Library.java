import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Library {
    private final String name;
    private final List<Book> books = new ArrayList<>();

    public Library(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название библиотеки не может быть пустым");
        }
        this.name = name.trim();
    }

    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Нельзя добавить null вместо книги");
        }
        books.add(book);
    }

    public List<Book> findByTitle(String query) {
        List<Book> result = new ArrayList<>();
        if (query == null || query.isBlank()) {
            return result;
        }
        String normalized = query.trim().toLowerCase(Locale.ROOT);
        for (Book book : books) {
            if (book.getTitle().toLowerCase(Locale.ROOT).contains(normalized)) {
                result.add(book);
            }
        }
        return result;
    }

    public void printAllBooks() {
        System.out.println("Библиотека \"" + name + "\" (книг: " + books.size() + "):");
        for (int i = 0; i < books.size(); i++) {
            System.out.printf("  %d. %s%n", i + 1, books.get(i));
        }
    }
}
