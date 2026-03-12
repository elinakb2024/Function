import java.io.Serializable;
import java.util.ArrayList;

public class Library implements Serializable {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Reader> readers = new ArrayList<>();
    private ArrayList<Loan> loans = new ArrayList<>();

    // Додати книгу
    public void addBook(Book book) {

        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(book.getTitle())) {
                System.out.println("Помилка: така книга вже існує!");
                return;
            }
        }

        books.add(book);
        System.out.println("Книгу додано.");
    }

    // Додати читача
    public void addReader(Reader reader) {

        for (Reader r : readers) {
            if (r.getId() == reader.getId()) {
                System.out.println("Помилка: такий читач вже існує!");
                return;
            }
        }

        readers.add(reader);
        System.out.println("Читача додано.");
    }

    // Видати книгу
    public void loanBook(int bookIndex, int readerIndex) {

        if (books.isEmpty()) {
            System.out.println("Помилка: список книг порожній!");
            return;
        }

        boolean availableBook = false;

        for (Book b : books) {
            if (b.isAvailable()) {
                availableBook = true;
                break;
            }
        }

        if (!availableBook) {
            System.out.println("Помилка: всі книги вже видані!");
            return;
        }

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

    // Показати книги
    public void showBooks() {

        if (books.isEmpty()) {
            System.out.println("Помилка: список книг порожній!");
            return;
        }
        System.out.println("Список всіх книг (доступні і недоступні):");
        for (int i = 0; i < books.size(); i++) {
            System.out.println(i + ": " + books.get(i));
        }
    }

    // Показати читачів
    public void showReaders() {

        if (readers.isEmpty()) {
            System.out.println("Помилка: список читачів порожній!");
            return;
        }
        System.out.println("Список всіх читачів:");
        for (int i = 0; i < readers.size(); i++) {
            System.out.println(i + ": " + readers.get(i));
        }
    }

    // Показати видані книги
    public void showLoans() {

        if (books.isEmpty()) {
            System.out.println("Помилка: список книг порожній!");
            return;
        }

        if (loans.isEmpty()) {
            System.out.println("Помилка: жодна книга не видана!");
            return;
        }
        System.out.println("Список всіх виданих книг:");
        for (Loan l : loans) {
            System.out.println(l);
        }
    }

    public boolean isEmpty() {
        return books.isEmpty() && readers.isEmpty();
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public ArrayList<Reader> getReaders() {
        return readers;
    }
}