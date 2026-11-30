
package ic.solidosrevolucion;

import javax.swing.*;
import java.awt.*;

public class SolidosRevolucion extends JFrame {

    private JComboBox<String> cmbMetodo;
    private JTextField txtFuncion1, txtFuncion2, txtA, txtB;
    private JLabel lblFuncion2;
    private JTextArea areaResultado;

    public SolidosRevolucion() {
        setTitle("Sólidos de Revolución - Cálculo Integral");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Título
        JLabel titulo = new JLabel("Calculadora de Volumen de Sólidos de Revolución", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        panelPrincipal.add(titulo, BorderLayout.NORTH);

        // Formulario
        JPanel formulario = new JPanel(new GridLayout(6, 2, 8, 8));
        formulario.setBorder(BorderFactory.createTitledBorder("Parámetros"));

        formulario.add(new JLabel("Método:"));
        cmbMetodo = new JComboBox<>(new String[]{
                "Discos - eje X (giro alrededor de X)",
                "Discos - eje Y (giro alrededor de Y)",
                "Arandelas (R y r)"
        });
        formulario.add(cmbMetodo);

        formulario.add(new JLabel("Función f (o radio R):"));
        txtFuncion1 = new JTextField("x");
        formulario.add(txtFuncion1);

        lblFuncion2 = new JLabel("Radio interno r:");
        formulario.add(lblFuncion2);
        txtFuncion2 = new JTextField("x^2");
        txtFuncion2.setEnabled(false);
        formulario.add(txtFuncion2);

        formulario.add(new JLabel("Límite inferior (a):"));
        txtA = new JTextField("0");
        formulario.add(txtA);

        formulario.add(new JLabel("Límite superior (b):"));
        txtB = new JTextField("2");
        formulario.add(txtB);

        panelPrincipal.add(formulario, BorderLayout.CENTER);

        // Botones + resultado
        JPanel panelInferior = new JPanel(new BorderLayout(5, 5));

        JPanel botones = new JPanel(new FlowLayout());
        JButton btnCalcular = new JButton("Calcular Volumen");
        JButton btnLimpiar = new JButton("Limpiar");
        botones.add(btnCalcular);
        botones.add(btnLimpiar);

        areaResultado = new JTextArea(8, 50);
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(areaResultado);

        panelInferior.add(botones, BorderLayout.NORTH);
        panelInferior.add(scroll, BorderLayout.CENTER);

        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        add(panelPrincipal);

        // Eventos
        cmbMetodo.addActionListener(e -> {
            boolean esArandela = cmbMetodo.getSelectedIndex() == 2;
            txtFuncion2.setEnabled(esArandela);
            lblFuncion2.setEnabled(esArandela);
        });

        btnCalcular.addActionListener(e -> calcular());
        btnLimpiar.addActionListener(e -> {
            areaResultado.setText("");
            txtFuncion1.setText("");
            txtFuncion2.setText("");
            txtA.setText("");
            txtB.setText("");
        });
    }

    private void calcular() {
        try {
            int metodo = cmbMetodo.getSelectedIndex();
            double a = Double.parseDouble(txtA.getText().trim());
            double b = Double.parseDouble(txtB.getText().trim());
            if (a >= b) throw new IllegalArgumentException("a debe ser menor que b");

            String expr1 = txtFuncion1.getText().trim();
            String expr2 = txtFuncion2.getText().trim();

            IFuncion f1 = x -> Evaluador.evaluar(expr1, x);
            IFuncion f2 = x -> Evaluador.evaluar(expr2, x);

            double volumen;
            String descripcion;

            switch (metodo) {
                case 0:
                    volumen = CalculadoraSolidos.volumenDiscosEjeX(f1, a, b);
                    descripcion = String.format(
                        "Método de DISCOS (eje X)\n" +
                        "V = π ∫ [f(x)]² dx  desde %.3f hasta %.3f\n" +
                        "f(x) = %s", a, b, expr1);
                    break;
                case 1:
                    volumen = CalculadoraSolidos.volumenDiscosEjeY(f1, a, b);
                    descripcion = String.format(
                        "Método de DISCOS (eje Y)\n" +
                        "V = π ∫ [f(y)]² dy  desde %.3f hasta %.3f\n" +
                        "f(y) = %s", a, b, expr1);
                    break;
                default:
                    volumen = CalculadoraSolidos.volumenArandelas(f1, f2, a, b);
                    descripcion = String.format(
                        "Método de ARANDELAS\n" +
                        "V = π ∫ (R² - r²) dx  desde %.3f hasta %.3f\n" +
                        "R(x) = %s   r(x) = %s", a, b, expr1, expr2);
                    break;
            }

            areaResultado.setText(descripcion + "\n\n" +
                    String.format("Volumen ≈ %.6f unidades cúbicas", volumen) + "\n\n" +
                    "Nota: calculado con regla de Simpson compuesta\n" +
                    "(10,000 subintervalos de precisión).");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Verifica los valores numéricos de a y b.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SolidosRevolucion().setVisible(true));
    }
}