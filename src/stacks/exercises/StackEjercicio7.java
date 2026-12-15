package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio7 {

    public void run() {
        System.out.println("\nEjercicio 3.07: Eliminar valores");

        Deque<Integer> pila = new ArrayDeque<>();

        pila.push(7);
        pila.push(2);
        pila.push(4);
        pila.push(2);

        int eliminados = eliminar(pila, 2);

        System.out.println("Pila final: " + pila);
        System.out.println("Eliminados: " + eliminados);

        // Caso adicional
        System.out.println("Pila sin cambios: " + pila);
    }

    private int eliminar(Deque<Integer> pila, int buscar) {
        Deque<Integer> auxiliar = new ArrayDeque<>();
        int cantidad = 0;

        while (!pila.isEmpty()) {
            int valor = pila.pop();

            if (valor == buscar) {
                cantidad++;
            } else {
                auxiliar.push(valor);
            }
        }

        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }

        return cantidad;
    }
}