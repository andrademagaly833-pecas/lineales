package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio9 {

    private Deque<Integer> numeros = new ArrayDeque<>();
    private Deque<Integer> minimos = new ArrayDeque<>();

    public void run() {
        System.out.println("\nEjercicio 3.09: Consultar minimo");

        agregar(5);
        agregar(2);
        agregar(2);

        System.out.println("Retirado: " + retirar());
        System.out.println("Minimo: " + minimo());

        agregar(4);
        agregar(1);

        System.out.println("Retirado: " + retirar());
        System.out.println("Minimo: " + minimo());

        // Caso adicional
        agregar(3);
        System.out.println("Nuevo minimo: " + minimo());
    }

    private void agregar(int valor) {
        numeros.push(valor);

        if (minimos.isEmpty() || valor <= minimos.peek()) {
            minimos.push(valor);
        }
    }

    private int retirar() {
        if (numeros.isEmpty()) {
            throw new IllegalStateException("Pila vacia");
        }

        int valor = numeros.pop();

        if (valor == minimos.peek()) {
            minimos.pop();
        }

        return valor;
    }

    private int minimo() {
        if (minimos.isEmpty()) {
            throw new IllegalStateException("Pila vacia");
        }

        return minimos.peek();
    }
}