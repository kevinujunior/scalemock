
public class Library {
    private final MemberManager memberManager;
    private final BookManager bookManager;

    public Library(MemberManager memberManager,BookManager bookManager){
        this.memberManager = memberManager;
        this.bookManager = bookManager;
    }


    public void borrowBook(int id, int memberId){
        Book book = bookManager.searchBook(id);
        if(book.status.equals(BookStatus.AVAILABLE)){
            book.status = BookStatus.CHECKED;
            book.reservedBy = memberId;
        }
    }

    public void returnBook(int id){
        Book book = bookManager.searchBook(id);
        if(book.status.equals(BookStatus.CHECKED)){
            book.status = BookStatus.AVAILABLE;
            book.reservedBy = -1;
        }
    }


}