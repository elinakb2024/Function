import java.io.*;

public class Reader implements Externalizable {

    private int id;
    private String name;

    public Reader() {}

    public Reader(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {

        out.writeInt(id);
        out.writeUTF(name);

    }

    @Override
    public void readExternal(ObjectInput in) throws IOException {

        id = in.readInt();
        name = in.readUTF();

    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}