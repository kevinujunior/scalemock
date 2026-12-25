import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Library {
    private final MemberManager memberManager;
    private final ItemManager itemManager;
    private final FineStrategy fineStrategy;
    

    public Library(MemberManager memberManager, ItemManager itemManager,FineStrategy fineStrategy) {
        this.memberManager = memberManager;
        this.itemManager = itemManager;
        this.fineStrategy = fineStrategy;
    }

    public void borrowItem(int itemId, int memberId,int days) {
        if (memberManager.getMember(memberId).getFineDue() > 0) {
            throw new IllegalStateException("Pay your pending fine first");
        }
        itemManager.getItem(itemId).checkOut(memberId,days);
    }

    public long returnItem(int itemId) {
        LibraryItem item = itemManager.getItem(itemId);
        if (item.isAvailable())
            throw new IllegalStateException("Item is not borrowed");

        // read these before checkIn clears them
        Member member = memberManager.getMember(item.getBorrowerId());
        long fine = fineStrategy.calculate(item, LocalDate.now());

        item.checkIn();
        member.addFine(fine);
        return fine;
    }

    public void reserveItem(int itemId, int memberId) {
        memberManager.getMember(memberId);
        itemManager.getItem(itemId).reserve(memberId);
    }



    public long calculateFine(LocalDate dueDate, LocalDate returnDate, int finePerDay) {
        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
        return Math.max(0, daysLate) * finePerDay;   // no fine if on time
    }


    public long payFine(int memberId, long amount) {
        Member member = memberManager.getMember(memberId);
        member.payFine(amount);
        return member.getFineDue(); // remaining balance
    }
}