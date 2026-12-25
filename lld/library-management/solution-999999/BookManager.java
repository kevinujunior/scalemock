import java.util.*;

public class BookManager {
    private Map<Integer,Book> bookIds; 
    private Map<String,Book> bookTitle;
    private Map<Integer,Book> bookIsbn;

    public BookManager(){
        bookIds = new HashMap<>();
        bookTitle = new HashMap<>();
        bookIsbn = new HashMap<>();
    }


    public void addBook(Book book){
        if(!bookIds.containsKey(book.id)) {
            bookIds.put(book.id,book);
            bookTitle.put(book.title,book);
            bookIsbn.put(book.isbn,book);
        }
    }

    public void removeBook(int bookId){

        if(bookIds.containsKey(bookId)){
            Book book = bookIds.get(bookId);
            bookIds.remove(book.id);
            bookTitle.remove(book.title);
            bookIsbn.remove(book.isbn);
        }
    }

    public Book searchBook(int bookId){
        if(bookIds.containsKey(bookId)){
            return bookIds.get(bookId);
        }
        return null;
    }

    public Book searchBook(String title){
        if(bookTitle.containsKey(title)){
            return bookTitle.get(title);
        }
        return null;
    }

    public Book searchBook(int isbn){
        if(bookIsbn.containsKey(isbn)){
            return bookIsbn.get(isbn);
        }
        return null;
    }
}






