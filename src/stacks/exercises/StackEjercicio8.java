package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio8 {

    public void run() {
        System.out.println("([)] = " + diagnosticar("([)]"));
        System.out.println("a) = " + diagnosticar("a)"));
        System.out.println("a( = " + diagnosticar("a("));
        System.out.println("{[]} = " + diagnosticar("{[]}"));
    }

    private int diagnosticar(String texto) {

        Deque<Character> pila = new ArrayDeque<>();
        Deque<Integer> posiciones = new ArrayDeque<>();

        String apertura = "([{";
        String cierre = ")]}";

        for (int i = 0; i < texto.length(); i++) {

            char letra = texto.charAt(i);

            if (apertura.indexOf(letra) >= 0) {
                pila.push(letra);
                posiciones.push(i);

            } else if (cierre.indexOf(letra) >= 0) {

                int tipo = cierre.indexOf(letra);

                if (pila.isEmpty()) {
                    return i;
                }

                if (pila.pop() != apertura.charAt(tipo)) {
                    return i;
                }

                posiciones.pop();
            }
        }

        if (!pila.isEmpty()) {
            return texto.length();
        }

        return -1;
    }
}