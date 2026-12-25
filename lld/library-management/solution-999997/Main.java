public class Main {
    public static void main(String[] args) {
        ItemManager items = new ItemManager();
        MemberManager members = new MemberManager();
        Library library = new Library(members, items, new PerDayFineStrategy());
        library.addObserver(new ConsoleNotifier());

        items.addItem(new Book(1, "Sapiens", "Yuval Noah Harari", "978-0062316097"));
        members.register(new Member(1, "Udit"));
        members.register(new Member(2, "Asha"));
        members.register(new Member(3, "Ravi"));

        library.borrowItem(1, 1, 14);
        library.reserveItem(1, 2);
        System.out.println("Fine: " + library.returnItem(1));   // notifies Asha
        tryRun(() -> library.borrowItem(1, 3, 14));             // reserved by Asha
        tryRun(() -> items.removeItem(1));                      // still reserved
        library.borrowItem(1, 2, 14);
        library.returnItem(1);
        items.removeItem(1);
        System.out.println(items.searchByTitle("Sapiens"));     // []
    }

    private static void tryRun(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}