import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class LibraryEngineTest {

    private Library library;

    @Before
    public void setUp() {
        library = new Library();
    }

    @Test
    public void testAddAndSearchBook() {
        Book book = new Book("202", "Effective Java", "Joshua Bloch");
        library.addBook(book);

        Book found = library.searchBook("202");

        assertNotNull(found);
        assertEquals("Effective Java", found.getTitle());
    }

    @Test
    public void testIssueAndReturnFlow() {

        Book book = new Book("303", "Clean Code", "Robert Martin");
        library.addBook(book);

        boolean issueSuccess = library.issueBook("303");

        assertTrue(issueSuccess);
        assertTrue(library.searchBook("303").isIssued());

        boolean returnSuccess = library.returnBook("303");

        assertTrue(returnSuccess);
        assertFalse(library.searchBook("303").isIssued());
    }

    @Test
    public void testDeleteBook() {

        Book book = new Book("404", "Head First Java", "Kathy Sierra");
        library.addBook(book);

        boolean deleteSuccess = library.deleteBook("404");

        assertTrue(deleteSuccess);
        assertNull(library.searchBook("404"));
    }
}