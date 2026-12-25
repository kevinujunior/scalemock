public class Book {
    String title;
    int id;
    String author;
    BookStatus status;
    int isbn;
    int reservedBy;

    public Book(String title, int id, String author, int isbn){
        this.title = title;
        this.id = id;
        this.author = author;
        this.isbn = isbn;
        this.status = BookStatus.AVAILABLE;
    }



}