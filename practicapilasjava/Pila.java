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
public class Pila<T> {

    private Nodo<T> tope;
    private int tamano;

    /**
     * Inicializa una pila vacía.
     */
    public Pila() {
        this.tope = null;
        this.tamano = 0;
    }

    /**
     * Inserta un elemento hasta arriba (tope) de la pila.
     *
     * @param valor Elemento a apilar.
     */
    public void push(T valor) {
        Nodo<T> nuevoNodo = new Nodo<>(valor);
        nuevoNodo.setSiguiente(tope);
        tope = nuevoNodo;
        tamano++;
    }

    /**
     * Retira y devuelve el elemento ubicado en el tope de la pila.
     *
     * @return Elemento desapilado.
     * @throws IllegalStateException Si la pila está vacía.
     */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía; no es posible desapilar.");
        }
        T valorExtraido = tope.getDato();
        tope = tope.getSiguiente();
        tamano--;
        return valorExtraido;
    }

    /**
     * Consulta el elemento en el tope de la pila sin retirarlo.
     *
     * @return Elemento en la cima de la pila.
     * @throws IllegalStateException Si la pila está vacía.
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía; no hay elemento en el tope.");
        }
        return tope.getDato();
    }

    /**
     * Verifica si la pila no contiene elementos.
     *
     * @return {@code true} si está vacía, {@code false} en caso contrario.
     */
    public boolean isEmpty() {
        return tope == null;
    }

    /**
     * Devuelve la cantidad actual de elementos en la pila.
     *
     * @return Número de elementos apilados.
     */
    public int getTamano() {
        return tamano;
    }

    /**
     * Obtiene el nodo actual en el tope de la pila.
     *
     * @return Nodo tope o {@code null} si está vacía.
     */
    public Nodo<T> getTope() {
        return tope;
    }
}
