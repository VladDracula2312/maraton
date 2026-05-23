/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Excepcion;

/**
 *
 * @author vladp
 */
public class OperacionInvalidaException extends Exception {

    public OperacionInvalidaException(String operacion) {
        super("Operacion invalida: '" + operacion + "'. Use: +, -, * o /");
    }
    
}
