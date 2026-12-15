package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo1 {

    public void run() {
        System.out.println("\nDemostracion 1: Validar delimitadores");

        String texto = "([])";
        System.out.println(texto + " -> " + validar(texto));

        texto = "([)]";
        System.out.println(texto + " -> " + validar(texto));

        texto = "a{b[c]}";
        System.out.println(texto + " -> " + validar(texto));
    }

    private boolean validar(String texto) {
        Deque<Character> datos = new ArrayDeque<>();

        for (char letra : texto.toCharArray()) {

            if (letra == '(' || letra == '[' || letra == '{') {
                datos.push(letra);
            }

            else if (letra == ')' || letra == ']' || letra == '}') {

                if (datos.isEmpty()) {
                    return false;
                }

                char ultimo = datos.pop();

                if (letra == ')' && ultimo != '(') {
                    return false;
                }

                if (letra == ']' && ultimo != '[') {
                    return false;
                }

                if (letra == '}' && ultimo != '{') {
                    return false;
                }
            }
        }

        return datos.isEmpty();
    }
}