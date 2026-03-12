import java.io.*;

public class Book implements Externalizable {

    private String title;
    private Author author;
    private boolean available = true;

    public Book() {}

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {

        out.writeUTF(title);
        out.writeObject(author);
        out.writeBoolean(available);

    }

    @Override
    public void readExternal(ObjectInput in)
            throws IOException, ClassNotFoundException {

        title = in.readUTF();
        author = (Author) in.readObject();
        available = in.readBoolean();

    }

    @Override
    public String toString() {
        return title + " (" + author + ")" +
                (available ? " [доступна]" : " [видана]");
    }
}