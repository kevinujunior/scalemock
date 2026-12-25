import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class PerDayFineStrategy implements FineStrategy {
    @Override
    public long calculate(LibraryItem item, LocalDate returnDate) {
        long daysLate = ChronoUnit.DAYS.between(item.getDueDate(), returnDate);
        return Math.max(0, daysLate) * item.getFinePerDay();
    }
}