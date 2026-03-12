public class Book {

    private String title;
    private Author author;
    private boolean available = true;


    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return title + " (" + author + ")" +
                (available ? " [доступна]" : " [видана]");
    }
}