import edu.hws.jcm.data.Expression;
import edu.hws.jcm.data.Parser;
import edu.hws.jcm.data.Variable;

public class AnalyticalFunction {

    private Parser parser;
    private Variable x;
    private Variable a;
    private Expression expression;
    private Expression derivative;

    public AnalyticalFunction(String formula) {

        parser = new Parser();
        x = new Variable("x");
        a = new Variable("a");

        parser.add(x);
        parser.add(a);

        expression = parser.parse(formula);
        derivative = expression.derivative(x);
    }

    public void setParameter(double value) {
        a.setVal(value);
    }

    public double evaluate(double xValue) {
        x.setVal(xValue);
        return expression.getVal();
    }

    public double evaluateDerivative(double xValue) {
        x.setVal(xValue);
        return derivative.getVal();
    }

    public double numericalDerivative(double xValue) {
        double h = 1e-5;
        return (evaluate(xValue + h) - evaluate(xValue - h)) / (2 * h);
    }
}