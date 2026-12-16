package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo2 {

    public void run() {
        System.out.println(invertir("Java usa pilas"));
        System.out.println(invertir("Hola mundo"));
        System.out.println(invertir("Computacion"));
        System.out.println(invertir(""));
    }

    private String invertir(String texto) {

        String limpio = texto.strip();

        if (limpio.isEmpty()) {
            return "";
        }

        Deque<String> pila = new ArrayDeque<>();

        String[] palabras = limpio.split("\\s+");

        for (String palabra : palabras) {
            pila.push(palabra);
        }

        String resultado = "";

        while (!pila.isEmpty()) {

            if (!resultado.isEmpty()) {
                resultado += " ";
            }

            resultado += pila.pop();
        }

        return resultado;
    }
}