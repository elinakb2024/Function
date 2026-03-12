import java.io.*;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Library library = new Library();

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== БІБЛІОТЕКА =====");
            System.out.println("1. Додати книгу");
            System.out.println("2. Додати читача");
            System.out.println("3. Видати книгу");
            System.out.println("4. Показати книги");
            System.out.println("5. Показати читачів");
            System.out.println("6. Показати видані книги");
            System.out.println("7. Зберегти у файл");
            System.out.println("8. Завантажити з файлу");
            System.out.println("0. Вихід");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    addReader();
                    break;

                case 3:
                    loanBook();
                    break;

                case 4:
                    library.showBooks();
                    break;

                case 5:
                    library.showReaders();
                    break;

                case 6:
                    library.showLoans();
                    break;

                case 7:
                    saveLibrary();
                    break;

                case 8:
                    loadLibrary();
                    break;
            }

        } while (choice != 0);

    }

    static void addBook() {

        System.out.print("\nНазва книги: ");
        String title = sc.nextLine();

        System.out.print("Автор: ");
        String authorName = sc.nextLine();

        Author author = new Author(authorName);
        Book book = new Book(title, author);

        library.addBook(book);
    }

    static void addReader() {

        System.out.print("\nID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Ім'я: ");
        String name = sc.nextLine();

        library.addReader(new Reader(id, name));
    }

    static void loanBook() {

        if (library.getBooks().isEmpty()) {
            System.out.println("Помилка: список книг порожній!");
            return;
        }

        if (library.getReaders().isEmpty()) {
            System.out.println("Помилка: список читачів порожній!");
            return;
        }

        System.out.println("\nОберіть книгу:");
        library.showBooks();
        int b = sc.nextInt();

        System.out.println("Оберіть читача:");
        library.showReaders();
        int r = sc.nextInt();

        library.loanBook(b, r);
    }

    static void saveLibrary() {

        if (library.isEmpty()) {
            System.out.println("Помилка: бібліотека порожня!");
            return;
        }

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream("library.dat"));

            out.writeObject(library);
            out.close();

            System.out.println("Дані збережено.");

        } catch (Exception e) {
            System.out.println("Помилка збереження файлу.");
        }
    }

    static void loadLibrary() {

        try {

            File file = new File("library.dat");

            if (!file.exists() || file.length() == 0) {
                System.out.println("Помилка: файл порожній або не існує!");
                return;
            }

            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(file));

            library = (Library) in.readObject();
            in.close();

            System.out.println("Дані завантажено.");

        } catch (Exception e) {
            System.out.println("Помилка читання файлу.");
        }
    }
}