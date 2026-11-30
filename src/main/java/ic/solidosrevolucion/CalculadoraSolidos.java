package ic.solidosrevolucion;

/**
 * Clase que contiene la lógica matemática para calcular
 * volúmenes de sólidos de revolución usando integración numérica.
 * 
 * Métodos:
 *  - Discos (eje X):   V = π ∫ [f(x)]² dx   desde a hasta b
 *  - Discos (eje Y):   V = π ∫ [f(y)]² dy   desde c hasta d
 *  - Arandelas (eje X): V = π ∫ (R(x)² - r(x)²) dx
 */
public class CalculadoraSolidos {

    private static final int NUM_SUBINTERVALOS = 10000; // Precisión de Simpson

    /**
     * Aplica la regla de Simpson 1/3 compuesta para integrar f en [a,b]
     */
    private static double integrarSimpson(IFuncion f, double a, double b) {
        if (a == b) return 0;
        int n = NUM_SUBINTERVALOS;
        if (n % 2 != 0) n++; // Simpson requiere n par
        double h = (b - a) / n;
        double suma = f.evaluar(a) + f.evaluar(b);
        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            suma += (i % 2 == 0 ? 2 : 4) * f.evaluar(x);
        }
        return suma * h / 3.0;
    }

    /** Volumen por método de DISCOS alrededor del eje X: V = π∫[f(x)]² dx */
    public static double volumenDiscosEjeX(IFuncion f, double a, double b) {
        IFuncion cuadrado = x -> {
            double y = f.evaluar(x);
            return y * y;
        };
        return Math.PI * integrarSimpson(cuadrado, a, b);
    }

    /** Volumen por método de DISCOS alrededor del eje Y: V = π∫[g(y)]² dy */
    public static double volumenDiscosEjeY(IFuncion g, double c, double d) {
        IFuncion cuadrado = y -> {
            double x = g.evaluar(y);
            return x * x;
        };
        return Math.PI * integrarSimpson(cuadrado, c, d);
    }

    /** Volumen por método de ARANDELAS: V = π∫(R² - r²) dx */
    public static double volumenArandelas(IFuncion R, IFuncion r, double a, double b) {
        IFuncion difCuadrados = x -> {
            double Rv = R.evaluar(x);
            double rv = r.evaluar(x);
            return Rv * Rv - rv * rv;
        };
        return Math.PI * integrarSimpson(difCuadrados, a, b);
    }
}