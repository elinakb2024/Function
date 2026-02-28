public class Func2 implements Function1D {

    private double a;

    public Func2(double a) {
        this.a = a;
    }

    @Override
    public double value(double x) {
        return Math.exp(-a * x * x) * Math.sin(x);
    }
}