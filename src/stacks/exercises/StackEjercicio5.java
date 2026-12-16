package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {

    public void run() {
        System.out.println("13 = " + convertir(13));
        System.out.println("8 = " + convertir(8));
        System.out.println("0 = " + convertir(0));
        System.out.println("25 = " + convertir(25));
    }

    private String convertir(int numero) {

        if (numero < 0) {
            throw new IllegalArgumentException("Número no válido");
        }

        if (numero == 0) {
            return "0";
        }

        Deque<Integer> pila = new ArrayDeque<>();

        while (numero > 0) {
            pila.push(numero % 2);
            numero = numero / 2;
        }

        String resultado = "";

        while (!pila.isEmpty()) {
            resultado += pila.pop();
        }

        return resultado;
    }
}