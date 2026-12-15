package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {

    public void run() {
        System.out.println("\nEjercicio 3.05: Decimal a binario");

        System.out.println("13 -> " + convertir(13));
        System.out.println("8 -> " + convertir(8));
        System.out.println("0 -> " + convertir(0));
        System.out.println("5 -> " + convertir(5));
    }

    private String convertir(int numero) {
        if (numero == 0) {
            return "0";
        }

        Deque<Integer> residuos = new ArrayDeque<>();

        while (numero > 0) {
            residuos.push(numero % 2);
            numero = numero / 2;
        }

        String resultado = "";

        while (!residuos.isEmpty()) {
            resultado += residuos.pop();
        }

        return resultado;
    }
}