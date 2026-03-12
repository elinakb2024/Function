import java.io.*;
import java.util.ArrayList;

public class Library implements Externalizable {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Reader> readers = new ArrayList<>();
    private ArrayList<Loan> loans = new ArrayList<>();

    public Library() {}

    public void addBook(Book b) {
        books.add(b);
    }

    public void addReader(Reader r) {
        readers.add(r);
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {

        out.writeInt(books.size());
        for (Book b : books)
            out.writeObject(b);

        out.writeInt(readers.size());
        for (Reader r : readers)
            out.writeObject(r);

        out.writeInt(loans.size());
        for (Loan l : loans)
            out.writeObject(l);
    }

    @Override
    public void readExternal(ObjectInput in)
            throws IOException, ClassNotFoundException {

        books = new ArrayList<>();
        readers = new ArrayList<>();
        loans = new ArrayList<>();

        int bookCount = in.readInt();
        for (int i = 0; i < bookCount; i++)
            books.add((Book) in.readObject());

        int readerCount = in.readInt();
        for (int i = 0; i < readerCount; i++)
            readers.add((Reader) in.readObject());

        int loanCount = in.readInt();
        for (int i = 0; i < loanCount; i++)
            loans.add((Loan) in.readObject());
    }

    public void showBooks() {

        if (books.isEmpty()) {
            System.out.println("Помилка: список книг порожній!");
            return;
        }

        for (int i = 0; i < books.size(); i++) {
            System.out.println(i + ": " + books.get(i));
        }
    }

    public void showReaders() {

        if (readers.isEmpty()) {
            System.out.println("Помилка: список читачів порожній!");
            return;
        }

        for (int i = 0; i < readers.size(); i++) {
            System.out.println(i + ": " + readers.get(i));
        }
    }

    public void showLoans() {

        if (loans.isEmpty()) {
            System.out.println("Помилка: немає виданих книг!");
            return;
        }

        for (Loan l : loans) {
            System.out.println(l);
        }
    }

    public void loanBook(int bookIndex, int readerIndex) {

        Book book = books.get(bookIndex);
        Reader reader = readers.get(readerIndex);

        if (!book.isAvailable()) {
            System.out.println("Помилка: книга вже видана!");
            return;
        }

        loans.add(new Loan(book, reader));
        book.setAvailable(false);

        System.out.println("Книгу видано.");
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public ArrayList<Reader> getReaders() {
        return readers;
    }

    public boolean isEmpty() {
        return books.isEmpty() && readers.isEmpty();
    }

}