package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {

    public void run() {
        System.out.println(reverse("Java"));
        System.out.println(reverse("a b"));
        System.out.println(reverse(""));
        System.out.println(reverse("Hola Mundo"));
    }

    private String reverse(String texto) {
        Deque<Character> pila = new ArrayDeque<>();

        for (char letra : texto.toCharArray()) {
            pila.push(letra);
        }

        String resultado = "";

        while (!pila.isEmpty()) {
            resultado += pila.pop();
        }

        return resultado;
    }
}