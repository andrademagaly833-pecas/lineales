
package stacks;

import java.util.Stack;
import models.Person;

public class StacksEjemplos {

    private int[] stack = new int[10];
    private int size = 0;

    public StacksEjemplos() {
        runStackEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }

    private void runStackEjemplo1() {
        System.out.println("EJEMPLO 1 - Stack con arreglo");

        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        System.out.println("Top: " + stack[size - 1]);

        int value = stack[--size];

        System.out.println("Saque -> " + value);
        System.out.println("Nuevo Top -> " + stack[size - 1]);
        System.out.println("Tamaño -> " + size);
        System.out.println("Capacidad -> " + stack.length);

        for (int i = size - 1; i >= 0; i--) {
            System.out.println(stack[i]);
        }

        System.out.println("Tamaño de la pila: " + size);
    }

    private void runEjemplo2() {
        System.out.println("\nEJEMPLO 2 - Stack de Java");

        Stack<Integer> pila = new Stack<>();

        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.push(40);
        pila.push(50);

        System.out.println("Tamaño: " + pila.size());
        System.out.println("Top: " + pila.peek());
        System.out.println("Pila: " + pila);

        int value = pila.pop();

        System.out.println("Saque -> " + value);
        System.out.println("Nuevo Top -> " + pila.peek());
        System.out.println("Tamaño -> " + pila.size());
        System.out.println("Está vacía -> " + pila.isEmpty());
    }

    private void runEjemplo3() {
        System.out.println("\nEJEMPLO 3 - Stack de Objetos");

        Stack<Person> pila = new Stack<>();

        pila.push(new Person(1, "Juan", 20));
        pila.push(new Person(2, "Maria", 22));
        pila.push(new Person(3, "Ana", 24));
        pila.push(new Person(4, "Pedro", 25));
        pila.push(new Person(5, "Juan", 30));

        System.out.println("Pila: " + pila);

        Person p = pila.pop();
        pila.pop();

        System.out.println("Elemento retirado: " + pila.pop());

        Person p2 = pila.peek();

        System.out.println("Elemento superior: " + p2);

        pila.push(p);

        System.out.println("Tamaño: " + pila.size());
        System.out.println("Pila final: " + pila);
    }

    private void runEjemplo4() {
        System.out.println("\nEJEMPLO 4 - Validador");

        String c = "(()[])";

        System.out.println(c + " -> "
                + (validar(c) ? "TRUE" : "FALSE"));
    }

    private boolean validar(String c) {
        Stack<Character> pila = new Stack<>();

        for (char letra : c.toCharArray()) {

            if (letra == '(' || letra == '[' || letra == '{') {
                pila.push(letra);
            }

            if (letra == ')' || letra == ']' || letra == '}') {

                if (pila.isEmpty()) {
                    return false;
                }

                char anterior = pila.pop();

                if (letra == ')' && anterior == '(') {
                    continue;
                }

                if (letra == ']' && anterior == '[') {
                    continue;
                }

                if (letra == '}' && anterior == '{') {
                    continue;
                }

                return false;
            }
        }

        return pila.isEmpty();
    }
}
