/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ic.solidosrevolucion;

/** Interfaz funcional que representa una función matemática y = f(x) */
@FunctionalInterface
public interface IFuncion {
    double evaluar(double x);
}