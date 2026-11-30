/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ic.solidosrevolucion;

/**
 * Evaluador simple de expresiones matemáticas.
 * Soporta: + - * / ^ ( ), x, pi, e, sin(), cos(), sqrt(), ln()
 */
public class Evaluador {

    public static double evaluar(String expr, double x) {
        String preparada = expr.replace(" ", "")
                               .replace("pi", String.valueOf(Math.PI))
                               .replace("e", String.valueOf(Math.E))
                               .replace("x", "(" + x + ")");
        return new Parser(preparada).parse();
    }

    private static class Parser {
        private final String s;
        private int pos = 0;

        Parser(String s) { this.s = s; }

        double parse() { return parseExpresion(); }

        private double parseExpresion() {
            double valor = parseTermino();
            while (pos < s.length()) {
                char c = s.charAt(pos);
                if (c == '+') { pos++; valor += parseTermino(); }
                else if (c == '-') { pos++; valor -= parseTermino(); }
                else break;
            }
            return valor;
        }

        private double parseTermino() {
            double valor = parseFactor();
            while (pos < s.length()) {
                char c = s.charAt(pos);
                if (c == '*') { pos++; valor *= parseFactor(); }
                else if (c == '/') { pos++; valor /= parseFactor(); }
                else break;
            }
            return valor;
        }

        private double parseFactor() {
            double base = parseAtomo();
            if (pos < s.length() && s.charAt(pos) == '^') {
                pos++;
                double exp = parseFactor();
                return Math.pow(base, exp);
            }
            return base;
        }

        private double parseAtomo() {
            if (pos >= s.length()) return 0;
            char c = s.charAt(pos);

            // Función con paréntesis: sin, cos, sqrt, ln
            for (String fn : new String[]{"sin", "cos", "sqrt", "ln"}) {
                if (s.startsWith(fn, pos)) {
                    pos += fn.length();
                    double arg = parseParentesis();
                    switch (fn) {
                        case "sin": return Math.sin(arg);
                        case "cos": return Math.cos(arg);
                        case "sqrt": return Math.sqrt(arg);
                        case "ln": return Math.log(arg);
                    }
                }
            }

            if (c == '(') {
                pos++;
                double v = parseExpresion();
                if (pos < s.length() && s.charAt(pos) == ')') pos++;
                return v;
            }

            if (c == '-') { pos++; return -parseAtomo(); }

            int inicio = pos;
            while (pos < s.length() &&
                   (Character.isDigit(s.charAt(pos)) || s.charAt(pos) == '.')) {
                pos++;
            }
            return Double.parseDouble(s.substring(inicio, pos));
        }

        private double parseParentesis() {
            if (pos < s.length() && s.charAt(pos) == '(') {
                pos++;
                double v = parseExpresion();
                if (pos < s.length() && s.charAt(pos) == ')') pos++;
                return v;
            }
            return parseAtomo();
        }
    }
}