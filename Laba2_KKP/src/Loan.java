import java.io.Serializable;

public class Loan implements Serializable {

    private final Book book;
    private final Reader reader;


    public Loan(Book book, Reader reader) {
        this.book = book;
        this.reader = reader;
    }

    @Override
    public String toString() {
        return book.getTitle() + " -> " + reader.getName();
    }
}