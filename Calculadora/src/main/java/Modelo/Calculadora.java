/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author vladp
 */
public class Calculadora {


    public static double suma(double a, double b) {
        try {
             return  a + b;
        } catch (NumberFormatException e) {
            System.out.println("Se registra otro caracter no numerico");
            return 0;
        }
    }

    public static double resta(double a, double b) {
        try {
            return a - b;
        } catch (NumberFormatException e) {
            System.out.println("Se registra otro caracter no numerico");
            return 0;
        }
    }

    public static double multiplicacion(double a, double b) {
        try {
            return  a * b;
        } catch (NumberFormatException e) {
            System.out.println("Se registra otro caracter no numerico");
            return 0;
        }
    }

    public static double division(double a, double b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.out.println("Division por cero.");
            try {
            } catch (NumberFormatException i) {
                System.out.println("Se registra otro caracter no numerico");
            }
            return 0.0;
        }
    }
}
