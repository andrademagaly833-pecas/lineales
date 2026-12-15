package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo2 {

    public void run() {
        System.out.println("\nDemostracion 2: Invertir palabras");

        System.out.println(invertir("Java usa pilas"));
        System.out.println(invertir("uno dos tres"));
        System.out.println(invertir("Hola mundo"));
    }

    private String invertir(String frase) {
        Deque<String> palabras = new ArrayDeque<>();

        String limpia = frase.trim();

        if (limpia.isEmpty()) {
            return "";
        }

        String[] partes = limpia.split("\\s+");

        for (String palabra : partes) {
            palabras.push(palabra);
        }

        String resultado = "";

        while (!palabras.isEmpty()) {

            if (!resultado.isEmpty()) {
                resultado += " ";
            }

            resultado += palabras.pop();
        }

        return resultado;
    }
}