package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio6 {

    public void run() {
        System.out.println("\nEjercicio 3.06: Copiar una pila");

        Deque<Integer> original = new ArrayDeque<>();

        original.push(3);
        original.push(2);
        original.push(1);

        Deque<Integer> copia = copiar(original);

        System.out.println("Original: " + original);
        System.out.println("Copia: " + copia);

        // Caso adicional
        Deque<Integer> otra = new ArrayDeque<>();
        otra.push(5);
        otra.push(5);

        System.out.println("Otra copia: " + copiar(otra));
    }

    private Deque<Integer> copiar(Deque<Integer> original) {
        Deque<Integer> auxiliar = new ArrayDeque<>();
        Deque<Integer> copia = new ArrayDeque<>();

        while (!original.isEmpty()) {
            auxiliar.push(original.pop());
        }

        while (!auxiliar.isEmpty()) {
            int valor = auxiliar.pop();

            original.push(valor);
            copia.push(valor);
        }

        return copia;
    }
}