public class Member {
    private final int id;
    private final String name;
    private long fineDue;

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public synchronized long getFineDue() { return fineDue; }
    public synchronized void addFine(long amount) { fineDue += amount; }

    public synchronized void payFine(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > fineDue) {
            throw new IllegalArgumentException("Amount exceeds fine due: " + fineDue);
        }
        fineDue -= amount;
    }
}