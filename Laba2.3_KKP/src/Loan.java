import java.io.*;

public class Loan implements Externalizable {

    private Book book;
    private Reader reader;

    public Loan() {}

    public Loan(Book book, Reader reader) {
        this.book = book;
        this.reader = reader;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {

        out.writeObject(book);
        out.writeObject(reader);

    }

    @Override
    public void readExternal(ObjectInput in)
            throws IOException, ClassNotFoundException {

        book = (Book) in.readObject();
        reader = (Reader) in.readObject();

    }

    @Override
    public String toString() {
        return book.getTitle() + " -> " + reader;
    }
}