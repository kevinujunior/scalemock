import java.util.*;

public class ItemManager {
    private final Map<Integer, LibraryItem> byId = new HashMap<>();
    private final Map<String, List<LibraryItem>> byTitle = new HashMap<>();
    private final Map<String, List<LibraryItem>> byAuthor = new HashMap<>();
    private final Map<String, List<LibraryItem>> byIsbn = new HashMap<>();

    public synchronized void addItem(LibraryItem item) {
        if (byId.putIfAbsent(item.getId(), item) != null) {
            throw new IllegalArgumentException("Item id already exists: " + item.getId());
        }
        index(byTitle, item.getTitle(), item);
        index(byAuthor, item.getAuthor(), item);
        index(byIsbn, normalizeIsbn(item.getIsbn()), item);
    }

    public synchronized void removeItem(int id) {
        LibraryItem item = getItem(id);
        item.markRemoved(); // throws if borrowed or reserved
        byId.remove(id);
        unindex(byTitle, item.getTitle(), item);
        unindex(byAuthor, item.getAuthor(), item);
        unindex(byIsbn, normalizeIsbn(item.getIsbn()), item);
    }

    // Throws if the item does not exist, so callers never get null.
    public synchronized LibraryItem getItem(int id) {
        LibraryItem item = byId.get(id);
        if (item == null) {
            throw new IllegalArgumentException("No item with id: " + id);
        }
        return item;
    }

    public synchronized List<LibraryItem> searchByTitle(String title) {
        return find(byTitle, title);
    }

    public synchronized List<LibraryItem> searchByAuthor(String author) {
        return find(byAuthor, author);
    }

    public synchronized List<LibraryItem> searchByIsbn(String isbn) {
        return find(byIsbn, normalizeIsbn(isbn));
    }

    private void index(Map<String, List<LibraryItem>> map, String key, LibraryItem item) {
        if (key != null) {
            map.computeIfAbsent(normalize(key), k -> new ArrayList<>()).add(item);
        }
    }

    private void unindex(Map<String, List<LibraryItem>> map, String key, LibraryItem item) {
        if (key != null) {
            map.computeIfPresent(normalize(key), (k, list) -> {
                list.remove(item);
                return list.isEmpty() ? null : list;
            });
        }
    }

    private List<LibraryItem> find(Map<String, List<LibraryItem>> map, String key) {
        if (key == null) return List.of();
        return List.copyOf(map.getOrDefault(normalize(key), List.of()));
    }

    private String normalize(String s) {
        return s.trim().toLowerCase(Locale.ROOT);
    }

    private String normalizeIsbn(String isbn) {
        return isbn == null ? null : isbn.replaceAll("[\\s-]", "");
    }
}
