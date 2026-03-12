import java.io.*;
import java.util.ArrayList;

public class Library implements Serializable {

    private transient ArrayList<Book> books = new ArrayList<>();
    private transient ArrayList<Reader> readers = new ArrayList<>();
    private transient ArrayList<Loan> loans = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addReader(Reader reader) {
        readers.add(reader);
    }

    public void loanBook(int b, int r) {

        Book book = books.get(b);
        Reader reader = readers.get(r);

        if (!book.isAvailable()) {
            System.out.println("Книга вже видана!");
            return;
        }

        loans.add(new Loan(book, reader));
        book.setAvailable(false);
    }

    public void showBooks() {

        if (books.isEmpty()) {
            System.out.println("Список книг порожній");
            return;
        }

        for (int i = 0; i < books.size(); i++)
            System.out.println(i + ": " + books.get(i));
    }

    public void showReaders() {

        if (readers.isEmpty()) {
            System.out.println("Список читачів порожній");
            return;
        }

        for (int i = 0; i < readers.size(); i++)
            System.out.println(i + ": " + readers.get(i));
    }

    public void showLoans() {

        if (loans.isEmpty()) {
            System.out.println("Немає виданих книг");
            return;
        }

        for (Loan l : loans)
            System.out.println(l);
    }

    // --- власна серіалізація ---

    private void writeObject(ObjectOutputStream out) throws IOException {

        out.defaultWriteObject();

        out.writeInt(books.size());
        for (Book b : books) {
            out.writeUTF(b.getTitle());
            out.writeUTF(b.getAuthor().getName());
            out.writeBoolean(b.isAvailable());
        }

        out.writeInt(readers.size());
        for (Reader r : readers) {
            out.writeInt(r.getId());
            out.writeUTF(r.getName());
        }

        out.writeInt(loans.size());
        for (Loan l : loans) {
            out.writeUTF(l.getBook().getTitle());
            out.writeUTF(l.getReader().getName());
        }
    }

    private void readObject(ObjectInputStream in)
            throws IOException, ClassNotFoundException {

        in.defaultReadObject();

        books = new ArrayList<>();
        readers = new ArrayList<>();
        loans = new ArrayList<>();

        int bookCount = in.readInt();

        for (int i = 0; i < bookCount; i++) {

            String title = in.readUTF();
            String authorName = in.readUTF();
            boolean available = in.readBoolean();

            Author a = new Author(authorName);
            Book b = new Book(title, a);
            b.setAvailable(available);

            books.add(b);
        }

        int readerCount = in.readInt();

        for (int i = 0; i < readerCount; i++) {

            int id = in.readInt();
            String name = in.readUTF();

            readers.add(new Reader(id, name));
        }

        int loanCount = in.readInt();

        for (int i = 0; i < loanCount; i++) {

            String bookTitle = in.readUTF();
            String readerName = in.readUTF();

            Book book = null;
            Reader reader = null;

            for (Book b : books)
                if (b.getTitle().equals(bookTitle))
                    book = b;

            for (Reader r : readers)
                if (r.getName().equals(readerName))
                    reader = r;

            if (book != null && reader != null)
                loans.add(new Loan(book, reader));
        }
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