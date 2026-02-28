import java.io.*;
import java.util.*;

public class TableFunctionTreeSet {

    private TreeSet<Point> data = new TreeSet<>();

    public void loadFromCSV(String filename) throws IOException {

        data.clear();

        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = reader.readLine()) != null) {

            line = line.trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split(",");
            if (parts.length < 2) continue;

            double x = Double.parseDouble(parts[0].trim());
            double y = Double.parseDouble(parts[1].trim());

            data.add(new Point(x, y));
        }

        reader.close();
    }

    public TreeSet<Point> getData() {
        return data;
    }
}