public class Main {
    public static void main(String[] args) {
        // Start your implementation here

        BookManager bookManager = new BookManager();
        Book book = new Book("Sapiens" , 1 , "Udit" , 1234);
        bookManager.addBook(book);
        
    }
}