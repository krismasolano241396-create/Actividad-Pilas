/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividadpilas;

/**
 *
 * @author krism
 */
public class Pila<T >{
    private Nodo < T> cima;
    private int size;
    private static class Nodo < T>{
        private T dato;
        private Nodo< T> siguiente;
        
        public Nodo (T dato){
            this.dato= dato;
            this. siguiente= null;
            
        }
        
        }
  public Pila(){
      this.cima= null;
      this.size= 0;
  }
  public void push (T dato ){
      Nodo<T> nuevo= new Nodo<>(dato);
      nuevo.siguiente= cima;
      cima= nuevo;
      size ++;
  }
  public T pop(){
      if(cima== null){
          System.out.println("La pila esta vacía");
          return null;
         }
      T dato = cima.dato;
      cima = cima.siguiente;
      size --;
      
      return dato;
          }
  
      public T peek(){
          if(cima== null){
              System.out.println("La pila esta vacia");
           return null;
                   
          }
          return cima.dato;
      }
      public boolean empty(){
          return cima== null;
      }
  }
      
  
    

