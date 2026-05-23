/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package Vista;

import Modelo.Calculadora;
import java.util.*;

/**
 *
 * @author Vlad Esteban Preciado Ruiz 0222410054
 *  Oscar Tapias
 *  Miguel Gonzalez
 */
public class App {

    public static Scanner leer = new Scanner(System.in);
    public static List<String> historial = new ArrayList<>();
    //"El usuario elegio" + operacion + el valor de a fue = a ... 
    public static double a, b;
    public static int op = 0;

    public static void main(String[] args) {
        do {
        menu();
        opciones();
        leerNumeros();
        } while (op != 6);
    }

    public static void menu() {
        System.out.println("**************MENU**********");
        System.out.println("1. suma");
        System.out.println("2. resta");
        System.out.println("3. multiplicacion");
        System.out.println("4. division");
        System.out.println("5. mostrar resultado");
        System.out.println("6. salir");
        System.out.println("*************************");
        System.out.print("Ingrese la opcion: ");
        try {
            op = leer.nextInt();
            if (6 > op || op < 1) {
                System.out.println("Numeros invalidos");
            }
        } catch (NumberFormatException ex) {
            System.out.println("Se registra un caracter diferente a un numerico");
        }
    }

    public static void leerNumeros() {
        try {
            a = leer.nextDouble();
            b = leer.nextDouble();
        } catch (NumberFormatException o) {
            System.out.println("Se registra un caracter diferente a un numerico");
        } finally {
            System.out.println("Fin del programa");
            leer.close();
        }
    }

    public static void opciones() {
        switch (op) {
            case 1:
                System.out.println(" Resultado " + Calculadora.suma(a, b));
                break;
            case 2:
                System.out.println(" Resultado " + Calculadora.resta(a, b));

                break;
            case 3:
                System.out.println(" Resultado " + Calculadora.multiplicacion(a, b));

                break;
            case 4:
                System.out.println(" Resultado " + Calculadora.division(a, b));

                break;
            case 5:
                historial.stream()
                        .forEach(System.out::println);
                break;
            case 6:
                historial.stream()
                        .forEach(System.out::println);
                System.out.println("Saliendo....");
                break;
            default:
                System.out.println("Opcion invalida");
                break;

        }
    }

}
