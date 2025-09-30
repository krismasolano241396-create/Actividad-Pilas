/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividadpilas;

/**
 *
 * @author krism
 */
public class ActividadPilas {

    public static void main(String[] args) {
      
        Pila<String> pila = new Pila<>();

       
        pila.push("Hola desconocido");
        pila.push("Software");
        pila.push("Estructura de datos");

       
        System.out.println("Elemento en la cima: " + pila.peek());

      
        while (!pila.empty()) {
            System.out.println("Sacando de la pila: " + pila.pop());
        }

      
        pila.pop();
    }
    
    
}
