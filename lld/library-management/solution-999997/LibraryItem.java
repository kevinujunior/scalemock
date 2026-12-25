import java.util.*;
import java.time.LocalDate;

public abstract class LibraryItem {
    private final int id;
    private final String title;
    private Integer borrowerId; // null means available
    private LocalDate dueDate;
    private boolean removed;
    private final Queue<Integer> reservations = new ArrayDeque<>();

    protected LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public int getFinePerDay() { return 5; }
    public String getAuthor() { return null; }
    public String getIsbn() { return null; }

    public synchronized Integer getBorrowerId() { return borrowerId; }
    public synchronized LocalDate getDueDate() { return dueDate; }
    public synchronized boolean isAvailable() { return borrowerId == null; }
    public synchronized boolean hasReservations() { return !reservations.isEmpty(); }
    public synchronized ItemStatus getStatus() {
        return isAvailable() ? ItemStatus.AVAILABLE : ItemStatus.CHECKED;
    }

    public synchronized void reserve(int memberId) {
        require(!removed, "Item has been removed");
        require(!isAvailable() || hasReservations(), "Item is available, just borrow it");
        require(!Objects.equals(borrowerId, memberId) && !reservations.contains(memberId),
                "You already have or reserved this item");
        reservations.add(memberId);
    }

    public synchronized void checkOut(int memberId, int days) {
        require(!removed, "Item has been removed");
        if (days <= 0) throw new IllegalArgumentException("Loan days must be positive");
        require(isAvailable(), "Item is already borrowed");
        require(!hasReservations() || reservations.peek() == memberId, "Reserved by another member");
        reservations.poll(); // does nothing if the queue is empty
        borrowerId = memberId;
        dueDate = LocalDate.now().plusDays(days);
    }

    // Returns the ID of the next waiting member, or null if nobody is waiting.
    public synchronized Integer checkIn() {
        require(!isAvailable(), "Item is not borrowed");
        borrowerId = null;
        dueDate = null;
        return reservations.peek();
    }

    public synchronized void markRemoved() {
        require(isAvailable() && !hasReservations(), "Cannot remove a borrowed or reserved item");
        removed = true;
    }

    private void require(boolean condition, String message) {
        if (!condition) throw new IllegalStateException(message + ": " + id);
    }

    @Override
    public synchronized String toString() {
        return getClass().getSimpleName() + " #" + id + " " + title + " (" + getStatus() + ")";
    }
}