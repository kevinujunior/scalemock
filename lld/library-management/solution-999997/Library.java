import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class Library {
    private final MemberManager memberManager;
    private final ItemManager itemManager;
    private final FineStrategy fineStrategy;
    private final List<AvailabilityObserver> observers = new CopyOnWriteArrayList<>();

    public Library(MemberManager memberManager, ItemManager itemManager, FineStrategy fineStrategy) {
        this.memberManager = memberManager;
        this.itemManager = itemManager;
        this.fineStrategy = fineStrategy;
    }

    public void addObserver(AvailabilityObserver observer) {
        observers.add(observer);
    }

    public void borrowItem(int itemId, int memberId, int days) {
        memberManager.getMember(memberId);
        itemManager.getItem(itemId).checkOut(memberId, days);
    }

    public void reserveItem(int itemId, int memberId) {
        memberManager.getMember(memberId);
        itemManager.getItem(itemId).reserve(memberId);
    }

    public long returnItem(int itemId) {
        LibraryItem item = itemManager.getItem(itemId);
        long fine;
        Integer nextId;

        synchronized (item) {
            if (item.isAvailable()) {
                throw new IllegalStateException("Item is not borrowed: " + itemId);
            }
            Member member = memberManager.getMember(item.getBorrowerId());
            fine = fineStrategy.calculate(item, LocalDate.now());
            nextId = item.checkIn();
            member.addFine(fine);
        }

        // Notify outside the lock, so a slow notifier does not block the item.
        if (nextId != null) {
            Member next = memberManager.getMember(nextId);
            observers.forEach(o -> o.onAvailable(next, item.getTitle()));
        }
        return fine;
    }

    public long payFine(int memberId, long amount) {
        Member member = memberManager.getMember(memberId);
        member.payFine(amount);
        return member.getFineDue();
    }
}