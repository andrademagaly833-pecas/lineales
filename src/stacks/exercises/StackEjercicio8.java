package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio8 {

    public void run() {
        System.out.println("\nEjercicio 3.08: Diagnostico");

        System.out.println("([)] -> " + diagnosticar("([)]"));
        System.out.println("a) -> " + diagnosticar("a)"));
        System.out.println("a( -> " + diagnosticar("a("));
        System.out.println("{[]} -> " + diagnosticar("{[]}"));

        // Caso adicional
        System.out.println("() -> " + diagnosticar("()"));
    }

    private int diagnosticar(String texto) {
        Deque<Character> pila = new ArrayDeque<>();
        Deque<Integer> posiciones = new ArrayDeque<>();

        for (int i = 0; i < texto.length(); i++) {
            char letra = texto.charAt(i);

            if (letra == '(' || letra == '[' || letra == '{') {
                pila.push(letra);
                posiciones.push(i);
            }

            else if (letra == ')' || letra == ']' || letra == '}') {

                if (pila.isEmpty()) {
                    return i;
                }

                char anterior = pila.pop();
                posiciones.pop();

                if (letra == ')' && anterior != '(') {
                    return i;
                }

                if (letra == ']' && anterior != '[') {
                    return i;
                }

                if (letra == '}' && anterior != '{') {
                    return i;
                }
            }
        }

        if (!pila.isEmpty()) {
            return texto.length();
        }

        return -1;
    }
}