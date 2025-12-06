import java.util.Objects;

class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public boolean equals(Object o) {
        // Быстрая проверка
        if (this == o) return true;

        // Проверка типа и null
        if (!(o instanceof Book)) return false;

        // Сравнение полей
        Book book = (Book) o;
        return year == book.year &&
                title.equals(book.title) &&
                author.equals(book.author);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, author, year);
    }

    @Override
    public String toString() {
        return title + " (" + author + ", " + year + ")";
    }
}
//При переопределении equals() всегда следуйте всем пяти соглашениям и не забывайте о согласованности с hashCode().