package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {

    public void run() {
        System.out.println("\nEjercicio 3.02: Invertir caracteres");

        System.out.println(invertir("Java"));
        System.out.println(invertir("a b"));
        System.out.println(invertir("Hola"));
    }

    private String invertir(String texto) {
        Deque<Character> letras = new ArrayDeque<>();

        for (int i = 0; i < texto.length(); i++) {
            letras.push(texto.charAt(i));
        }

        String resultado = "";

        while (!letras.isEmpty()) {
            resultado += letras.pop();
        }

        return resultado;
    }
}