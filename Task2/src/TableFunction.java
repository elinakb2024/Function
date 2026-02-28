import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class TableFunction implements Function1D {

    private ArrayList<Double> xs = new ArrayList<>();
    private ArrayList<Double> ys = new ArrayList<>();

    public TableFunction(String file) throws Exception {
        Scanner sc = new Scanner(new File(file));
        while (sc.hasNextDouble()) {
            xs.add(sc.nextDouble());
            ys.add(sc.nextDouble());
        }
        sc.close();
    }

    @Override
    public double value(double x) {
        for (int i = 0; i < xs.size() - 1; i++) {
            if (x >= xs.get(i) && x <= xs.get(i + 1)) {
                double x0 = xs.get(i);
                double x1 = xs.get(i + 1);
                double y0 = ys.get(i);
                double y1 = ys.get(i + 1);

                return y0 + (y1 - y0) * (x - x0) / (x1 - x0);
            }
        }
        return ys.get(ys.size() - 1);
    }
}