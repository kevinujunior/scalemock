public class Book extends LibraryItem {
    private final String author;
    private final String isbn;

    public Book(int id, String title, String author, String isbn) {
        super(id, title);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public String getAuthor() { return author; }

    @Override
    public String getIsbn() { return isbn; }
}