public class NumericalDifferentiator {

    private double h;

    public NumericalDifferentiator(double h) {
        this.h = h;
    }

    public double derivative(Function1D f, double x) {
        return (f.value(x + h) - f.value(x - h)) / (2 * h);
    }
}