public class Book {
    private final String title;
    private final String author;
    private final int year;

    public Book(String title, String author, int year) {
        if (title == null || title.isBlank() || author == null || author.isBlank()) {
            throw new IllegalArgumentException("Название и автор не могут быть пустыми");
        }
        if (year <= 0) {
            throw new IllegalArgumentException("Некорректный год издания: " + year);
        }
        this.title = title.trim();
        this.author = author.trim();
        this.year = year;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    @Override
    public String toString() {
        return String.format("\"%s\" — %s (%d)", title, author, year);
    }
}
