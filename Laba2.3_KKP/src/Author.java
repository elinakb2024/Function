import java.io.*;

public class Author implements Externalizable {

    private String name;

    public Author() {}

    public Author(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        out.writeUTF(name);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException {
        name = in.readUTF();
    }

    @Override
    public String toString() {
        return name;
    }
}