package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio1 {

    public void run() {
        Deque<Integer> pila = new ArrayDeque<>();

        pila.push(4);
        pila.push(7);

        System.out.println("Consulta: " + consultar(pila));
        System.out.println("Retirado: " + retirar(pila));
        System.out.println("Tamaño: " + pila.size());

        System.out.println(retirar(pila));
        System.out.println(consultar(pila));
    }

    private String consultar(Deque<Integer> pila) {
        if (pila.isEmpty()) {
            return "Pila vacía";
        }

        return String.valueOf(pila.peek());
    }

    private String retirar(Deque<Integer> pila) {
        if (pila.isEmpty()) {
            return "Pila vacía";
        }

        return String.valueOf(pila.pop());
    }
}