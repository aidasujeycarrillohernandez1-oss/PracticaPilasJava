package practicapilasjava;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aidas
 */
public class Prueba {

    /**
     * Entrada para ejecutar las pruebas de la pila.
     *
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        Pila<String> historialNavegacion = new Pila<>();

        System.out.println("¿Pila vacía al iniciar?: " + historialNavegacion.isEmpty());
        System.out.println("Tamaño inicial: " + historialNavegacion.getTamano());

        // Apilar elementos (push)
        historialNavegacion.push("A");
        historialNavegacion.push("B");
        historialNavegacion.push("C");

        System.out.println("\nDespués de hacer push de 3 elementos:");
        System.out.println("Tamaño actual: " + historialNavegacion.getTamano());
        System.out.println("Elemento en el tope (peek): " + historialNavegacion.peek());

        // Desapilar elementos (pop) - orden LIFO
        System.out.println("\nDesapilando elementos (orden LIFO):");
        while (!historialNavegacion.isEmpty()) {
            System.out.println("Pop -> " + historialNavegacion.pop()
                    + "  Restantes: " + historialNavegacion.getTamano());
        }

        System.out.println("\n¿Pila vacía al finalizar?: " + historialNavegacion.isEmpty());

        // Prueba de excepción al hacer pop en pila vacía
        try {
            historialNavegacion.pop();
        } catch (IllegalStateException ex) {
            System.out.println("Excepción controlada correctamente: " + ex.getMessage());
        }
    }
}