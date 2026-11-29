/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pila;

/**
 *
 * @author jhosw
 */
public class Pila {

    // Referencia al tope de la pila
    private Nodo tope;

    // Número de elementos almacenados
    private int tamanio;

    /**
     * Constructor de la pila.
     */
    public Pila() {
        tope = null;
        tamanio = 0;
    }

    /**
     * Verifica si la pila está vacía.
     *
     * @return true si está vacía, false en caso contrario.
     */
    public boolean estaVacia() {
        return tope == null;
    }

    /**
     * Inserta un elemento en el tope de la pila.
     *
     * @param dato valor a insertar.
     */
    public void push(int dato) {
        Nodo nuevo = new Nodo(dato);

        nuevo.setSiguiente(tope);
        tope = nuevo;

        tamanio++;
    }

    /**
     * Elimina el elemento del tope.
     *
     * @return dato eliminado.
     */
    public int pop() {

        if (estaVacia()) {
            throw new IllegalStateException("La pila esta vacia");
        }

        int dato = tope.getDato();

        tope = tope.getSiguiente();

        tamanio--;

        return dato;
    }

    /**
     * Consulta el elemento del tope sin eliminarlo.
     *
     * @return dato almacenado en el tope.
     */
    public int peek() {

        if (estaVacia()) {
            throw new IllegalStateException("La pila esta vacia");
        }

        return tope.getDato();
    }

    /**
     * Devuelve el número de elementos almacenados.
     *
     * @return tamaño de la pila.
     */
    public int size() {
        return tamanio;
    }

    /**
     * Muestra el contenido de la pila.
     *
     * @return cadena con los elementos.
     */
    @Override
    public String toString() {

        String resultado = "";

        Nodo aux = tope;

        while (aux != null) {
            resultado += "[" + aux.getDato() + "] -> ";
            aux = aux.getSiguiente();
        }

        resultado += "NULL";

        return resultado;
    }
}
