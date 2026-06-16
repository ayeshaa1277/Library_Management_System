import static org.junit.Assert.*;
import org.junit.Test;

public class LibraryTest {

    @Test
    public void testAddBook() {

        Library library = new Library();

        Book book = new Book(
                "101",
                "Java",
                "Ali");

        library.addBook(book);

        assertEquals(1,
                library.getBooks().size());
    }

    @Test
    public void testSearchBook() {

        Library library = new Library();

        library.addBook(
                new Book(
                        "101",
                        "Java",
                        "Ali"));

        assertNotNull(
                library.searchBook("101"));
    }

    @Test
    public void testDeleteBook() {

        Library library = new Library();

        library.addBook(
                new Book(
                        "101",
                        "Java",
                        "Ali"));

        assertTrue(
                library.deleteBook("101"));
    }
}