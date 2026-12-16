package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo1 {

    public void run() {
        String[] pruebas = {"([])", "([)]", "", "(", ")", "a{b[c]}"};

        for (String texto : pruebas) {
            System.out.println(texto + " = " + validar(texto));
        }
    }

    private boolean validar(String texto) {
        Deque<Character> pila = new ArrayDeque<>();

        String apertura = "([{";
        String cierre = ")]}";

        for (char letra : texto.toCharArray()) {

            if (apertura.indexOf(letra) != -1) {
                pila.push(letra);
            } else if (cierre.indexOf(letra) != -1) {

                int posicion = cierre.indexOf(letra);

                if (pila.isEmpty()) {
                    return false;
                }

                if (pila.pop() != apertura.charAt(posicion)) {
                    return false;
                }
            }
        }

        return pila.isEmpty();
    }
}