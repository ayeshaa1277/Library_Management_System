import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public Book searchBook(String id) {
        for (Book b : books) {
            if (b.getId().equals(id)) {
                return b;
            }
        }
        return null;
    }

    public boolean deleteBook(String id) {
        Book b = searchBook(id);

        if (b != null) {
            books.remove(b);
            return true;
        }

        return false;
    }

    public boolean issueBook(String id) {
        Book b = searchBook(id);

        if (b != null && !b.isIssued()) {
            b.issueBook();
            return true;
        }

        return false;
    }

    public boolean returnBook(String id) {
        Book b = searchBook(id);

        if (b != null && b.isIssued()) {
            b.returnBook();
            return true;
        }

        return false;
    }
}