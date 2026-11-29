/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pila;

/**
 *
 * @author jhosw
 */
public class PruebaPila {
    public static void main(String[] args){
            
        Pila pila = new Pila();

        System.out.println("=== PILA VACIA ===");
        System.out.println("¿Esta vacia?: " + pila.estaVacia());
        System.out.println();

        System.out.println("=== INSERTANDO ELEMENTOS ===");
        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40);

        System.out.println("Contenido: " + pila);
        System.out.println("Tamanio: " + pila.size());
        System.out.println();

        System.out.println("=== CONSULTAR TOPE ===");
        System.out.println("Elemento en el tope: " + pila.peek());
        System.out.println("Contenido: " + pila);
        System.out.println();

        System.out.println("=== ELIMINANDO ELEMENTOS ===");
        System.out.println("Dato eliminado: " + pila.pop());
        System.out.println("Contenido: " + pila);

        System.out.println("Dato eliminado: " + pila.pop());
        System.out.println("Contenido: " + pila);

        System.out.println();

        System.out.println("=== ESTADO ACTUAL ===");
        System.out.println("Tope: " + pila.peek());
        System.out.println("Tamanio: " + pila.size());
        System.out.println();

        System.out.println("=== VACIANDO PILA ===");

        while (!pila.estaVacia()) {
            System.out.println("Eliminado: " + pila.pop());
        }

        System.out.println();

        System.out.println("¿Esta vacia?: " + pila.estaVacia());

        try {
            pila.pop();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
