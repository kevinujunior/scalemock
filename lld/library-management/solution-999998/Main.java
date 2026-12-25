public class Main {
    public static void main(String[] args) {
        // Start your implementation here

        ItemManager items = new ItemManager();
        MemberManager members = new MemberManager();
        Library library = new Library(members, items, new PerDayFineStrategy());
        items.addItem(new Book(1, "Sapiens", "Yuval Noah Harari", "978-0062316097"));
        items.addItem(new Book(2, "Sapiens", "Yuval Noah Harari", "978-0062316097"));
        items.addItem(new Magazine(3, "National Geographic", 12));
        items.addItem(new DVD(4, "Inception", "Christopher Nolan"));
        members.register(new Member(1, "Udit"));

        System.out.println(items.searchByTitle("sapiens"));
        System.out.println(items.searchByAuthor("Yuval Noah Harari"));
        System.out.println(items.searchByIsbn("9780062316097"));

        library.borrowItem(1, 1, 54);
        
    }
}