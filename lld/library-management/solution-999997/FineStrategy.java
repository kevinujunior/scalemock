import java.time.LocalDate;

public interface FineStrategy {
    long calculate(LibraryItem item, LocalDate returnDate);
}