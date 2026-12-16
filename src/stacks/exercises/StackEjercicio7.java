package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio7 {

    public void run() {
        Deque<Integer> pila = new ArrayDeque<>();

        pila.push(2);
        pila.push(4);
        pila.push(2);
        pila.push(7);

        int eliminados = eliminar(pila, 2);

        System.out.println("Pila final: " + pila);
        System.out.println("Eliminados: " + eliminados);
    }

    private int eliminar(Deque<Integer> pila, int objetivo) {

        Deque<Integer> auxiliar = new ArrayDeque<>();
        int cantidad = 0;

        while (!pila.isEmpty()) {
            int numero = pila.pop();

            if (numero == objetivo) {
                cantidad++;
            } else {
                auxiliar.push(numero);
            }
        }

        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }

        return cantidad;
    }
}