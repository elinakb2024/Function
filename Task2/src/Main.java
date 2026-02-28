public class Main {

    public static void main(String[] args) throws Exception {

        double xStart = 1.5;
        double xEnd = 6.5;
        double step = 0.05;
        double h = 1e-5;

        NumericalDifferentiator diff = new NumericalDifferentiator(h);
        FunctionSaver saver = new FunctionSaver();

        saver.save("func1.txt", new Func1(), xStart, xEnd, step, diff);

        saver.save("func2_a05.txt", new Func2(0.5), xStart, xEnd, step, diff);
        saver.save("func2_a10.txt", new Func2(1.0), xStart, xEnd, step, diff);
        saver.save("func2_a15.txt", new Func2(1.5), xStart, xEnd, step, diff);

        saver.save("table_func.txt",
                new TableFunction("sin_table.txt"),
                xStart, xEnd, step, diff);

        System.out.println("Refactored version complete.");
    }
}