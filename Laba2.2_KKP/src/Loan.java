import java.io.Serializable;

public class Loan implements Serializable {

    private final transient Book book;
    private final transient Reader reader;


    public Loan(Book book, Reader reader) {
        this.book = book;
        this.reader = reader;
    }

    public Book getBook() {
        return book;
    }

    public Reader getReader() {
        return reader;
    }

    @Override
    public String toString() {
        return book.getTitle() + " -> " + reader.getName();
    }
}