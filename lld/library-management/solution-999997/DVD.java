public class DVD extends LibraryItem {
    private final String director;

    public DVD(int id, String title, String director) {
        super(id, title);
        this.director = director;
    }

    public String getDirector() { return director; }
}
