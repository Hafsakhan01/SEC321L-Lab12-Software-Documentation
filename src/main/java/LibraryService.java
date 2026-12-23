import java.util.HashMap;
import java.util.Map;
/**
 * Provides services for managing books in a library catalogue.
 */
public class LibraryService {

    private final Map<String, Integer> catalogue = new HashMap<>();
    /**
     * Adds copies of a book to the library catalogue.
     *
     * @param title the title of the book
     * @param copies the number of copies to add
     * @return the total number of copies after adding
     */
    public int addBook(String title, int copies) {
        catalogue.merge(title, copies, Integer::sum);
        return catalogue.get(title);
    }
    /**
     * Issues one copy of the given title from the catalogue.
     *
     * @param title the title of the book to issue
     * @return the number of copies remaining after the issue
     * @throws BookUnavailableException if no copies of the book are available
     */
    public int issueBook(String title) throws BookUnavailableException {
        if (catalogue.getOrDefault(title, 0) <= 0) {
            throw new BookUnavailableException(
                "'" + title + "' has no copies available."
            );
        }
        catalogue.merge(title, -1, Integer::sum);
        return catalogue.get(title);
    }
    /**
     * Returns one copy of a book to the library catalogue.
     *
     * @param title the title of the book to return
     * @return the total number of copies after returning
     */
    public int returnBook(String title) {
        catalogue.merge(title, 1, Integer::sum);
        return catalogue.get(title);
    }
}
