package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo3 {

    public void run() {
        System.out.println("\nDemostracion 3: Evaluar expresiones");

        System.out.println(evaluar("8 3 - 2 *"));
        System.out.println(evaluar("7 2 /"));
        System.out.println(evaluar("5 4 +"));
    }

    private int evaluar(String expresion) {
        Deque<Integer> numeros = new ArrayDeque<>();

        String[] partes = expresion.split(" ");

        for (String dato : partes) {

            if (dato.equals("+") || dato.equals("-")
                    || dato.equals("*") || dato.equals("/")) {

                int segundo = numeros.pop();
                int primero = numeros.pop();
                int resultado = 0;

                if (dato.equals("+")) {
                    resultado = primero + segundo;
                }

                if (dato.equals("-")) {
                    resultado = primero - segundo;
                }

                if (dato.equals("*")) {
                    resultado = primero * segundo;
                }

                if (dato.equals("/")) {
                    resultado = primero / segundo;
                }

                numeros.push(resultado);

            } else {
                numeros.push(Integer.parseInt(dato));
            }
        }

        return numeros.pop();
    }
}