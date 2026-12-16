package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo3 {

    public void run() {
        probar("8 3 - 2 *");
        probar("7 2 /");
        probar("-4 2 *");
        probar("4 0 /");
        probar("2 3");
    }

    private void probar(String expresion) {
        try {
            System.out.println(expresion + " = " + evaluar(expresion));
        } catch (Exception e) {
            System.out.println(expresion + " = Error: " + e.getMessage());
        }
    }

    private int evaluar(String expresion) {

        if (expresion.isBlank()) {
            throw new IllegalArgumentException("Expresion vacia");
        }

        Deque<Integer> pila = new ArrayDeque<>();

        String[] partes = expresion.trim().split("\\s+");

        for (String parte : partes) {

            if (!parte.equals("+") && !parte.equals("-")
                    && !parte.equals("*") && !parte.equals("/")) {

                pila.push(Integer.parseInt(parte));

            } else {

                if (pila.size() < 2) {
                    throw new IllegalArgumentException("Faltan numeros");
                }

                int segundo = pila.pop();
                int primero = pila.pop();
                int resultado;

                switch (parte) {
                    case "+":
                        resultado = primero + segundo;
                        break;
                    case "-":
                        resultado = primero - segundo;
                        break;
                    case "*":
                        resultado = primero * segundo;
                        break;
                    default:
                        if (segundo == 0) {
                            throw new IllegalArgumentException("Division por cero");
                        }
                        resultado = primero / segundo;
                }

                pila.push(resultado);
            }
        }

        if (pila.size() != 1) {
            throw new IllegalArgumentException("Sobran numeros");
        }

        return pila.pop();
    }
}