package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio1 {

    public void run() {
        System.out.println("\nEjercicio 3.01: Registro de numeros");

        Deque<Integer> pila = new ArrayDeque<>();

        pila.push(4);
        pila.push(7);

        consultar(pila);
        retirar(pila);

        System.out.println("Tamano final: " + pila.size());

        retirar(pila);
        consultar(pila);
    }

    private void consultar(Deque<Integer> pila) {
        if (pila.isEmpty()) {
            System.out.println("Pila vacia");
        } else {
            System.out.println("Ultimo valor: " + pila.peek());
        }
    }

    private void retirar(Deque<Integer> pila) {
        if (pila.isEmpty()) {
            System.out.println("Pila vacia");
        } else {
            System.out.println("Retirado: " + pila.pop());
        }
    }
}