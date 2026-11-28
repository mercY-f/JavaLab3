public class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        setTitle(title);
        setAuthor(author);
        setYear(year);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название книги не может быть пустым");
        }
        this.title = title.trim();
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Автор не может быть пустым");
        }
        this.author = author.trim();
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year <= 0 || year > 2100) {
            throw new IllegalArgumentException("Некорректный год издания: " + year);
        }
        this.year = year;
    }

    public void printInfo() {
        System.out.printf("Книга: \"%s\", автор: %s, год издания: %d%n", title, author, year);
    }
}
