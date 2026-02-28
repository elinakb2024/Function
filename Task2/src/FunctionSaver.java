import java.io.PrintWriter;

public class FunctionSaver {

    public void save(String filename,
                     Function1D f,
                     double xs, double xe,
                     double step,
                     NumericalDifferentiator diff) throws Exception {

        PrintWriter pw = new PrintWriter(filename);
        pw.println("x\tf(x)\tf'(x)");

        for (double x = xs; x <= xe; x += step) {
            pw.printf("%.4f\t%.12e\t%.12e\n",
                    x,
                    f.value(x),
                    diff.derivative(f, x));
        }

        pw.close();
    }
}