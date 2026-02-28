import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.Map;

public class FunctionPlotter extends JFrame {

    private JTextField formulaField;
    private JTextField parameterField;
    private JTextField minField;
    private JTextField maxField;
    private JTextField stepField;

    private XYSeriesCollection dataset;

    public FunctionPlotter() {

        setTitle("Function Plotter");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();

        formulaField = new JTextField("exp(-a*x)*sin(x)", 20);
        parameterField = new JTextField("1.0", 5);
        minField = new JTextField("-5", 5);
        maxField = new JTextField("5", 5);
        stepField = new JTextField("0.1", 5);

        JButton plotButton = new JButton("Plot Analytical");
        JButton treeMapButton = new JButton("Plot CSV (TreeMap)");
        JButton treeSetButton = new JButton("Plot CSV (TreeSet)");

        topPanel.add(new JLabel("f(x) = "));
        topPanel.add(formulaField);
        topPanel.add(new JLabel("a = "));
        topPanel.add(parameterField);
        topPanel.add(new JLabel("Min:"));
        topPanel.add(minField);
        topPanel.add(new JLabel("Max:"));
        topPanel.add(maxField);
        topPanel.add(new JLabel("Step:"));
        topPanel.add(stepField);

        topPanel.add(plotButton);
        topPanel.add(treeMapButton);
        topPanel.add(treeSetButton);

        add(topPanel, BorderLayout.NORTH);

        dataset = new XYSeriesCollection();

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Function and Derivative",
                "X",
                "Y",
                dataset,
                PlotOrientation.VERTICAL,
                true,
                true,
                false
        );

        ChartPanel chartPanel = new ChartPanel(chart);
        add(chartPanel, BorderLayout.CENTER);

        plotButton.addActionListener(e -> plotFunction());
        treeMapButton.addActionListener(e -> plotFromTreeMap());
        treeSetButton.addActionListener(e -> plotFromTreeSet());
    }

    private void plotFunction() {

        dataset.removeAllSeries();

        try {
            String formula = formulaField.getText();

            double a = 0;
            try {
                a = Double.parseDouble(parameterField.getText());
            } catch (Exception ignored) {
            }

            double min = Double.parseDouble(minField.getText());
            double max = Double.parseDouble(maxField.getText());
            double step = Double.parseDouble(stepField.getText());

            AnalyticalFunction function = new AnalyticalFunction(formula);
            function.setParameter(a);

            XYSeries fSeries = new XYSeries("f(x)");
            XYSeries dSeries = new XYSeries("Symbolic derivative");
            XYSeries nSeries = new XYSeries("Numerical derivative");

            for (double x = min; x <= max; x += step) {
                fSeries.add(x, function.evaluate(x));
                dSeries.add(x, function.evaluateDerivative(x));
                nSeries.add(x, function.numericalDerivative(x));
            }

            dataset.addSeries(fSeries);
            dataset.addSeries(dSeries);
            dataset.addSeries(nSeries);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private File chooseFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile();
        }
        return null;
    }

    private void plotFromTreeMap() {

        dataset.removeAllSeries();
        File file = chooseFile();
        if (file == null) return;

        try {
            TableFunctionTreeMap table = new TableFunctionTreeMap();
            table.loadFromCSV(file.getAbsolutePath());

            XYSeries series = new XYSeries("Table (TreeMap)");

            for (Map.Entry<Double, Double> entry : table.getData().entrySet()) {
                series.add(entry.getKey(), entry.getValue());
            }

            dataset.addSeries(series);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void plotFromTreeSet() {

        dataset.removeAllSeries();
        File file = chooseFile();
        if (file == null) return;

        try {
            TableFunctionTreeSet table = new TableFunctionTreeSet();
            table.loadFromCSV(file.getAbsolutePath());

            XYSeries series = new XYSeries("Table (TreeSet)");

            for (Point p : table.getData()) {
                series.add(p.getX(), p.getY());
            }

            dataset.addSeries(series);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FunctionPlotter frame = new FunctionPlotter();
            frame.setVisible(true);
        });
    }
}