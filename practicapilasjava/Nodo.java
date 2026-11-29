package practicapilasjava;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aidas
 * @param <T>
 */
public class Nodo<T> {

    private T dato;
    private Nodo<T> siguiente;

    /**
     * Crea un nuevo nodo con el valor indicado y referencia siguiente nula.
     *
     * @param dato Elemento a almacenar en el nodo.
     */
    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    /**
     * Obtiene el dato almacenado en el nodo.
     *
     * @return Valor del nodo.
     */
    public T getDato() {
        return dato;
    }

    /**
     * Actualiza el dato almacenado en el nodo.
     *
     * @param dato Nuevo valor del nodo.
     */
    public void setDato(T dato) {
        this.dato = dato;
    }

    /**
     * Obtiene la referencia al siguiente nodo en la pila.
     *
     * @return Siguiente nodo o {@code null} si no existe.
     */
    public Nodo<T> getSiguiente() {
        return siguiente;
    }

    /**
     * Establece la referencia al siguiente nodo en la pila.
     *
     * @param siguiente Nodo que quedará debajo en la pila.
     */
    public void setSiguiente(Nodo<T> siguiente) {
        this.siguiente = siguiente;
    }
}
