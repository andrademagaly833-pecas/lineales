
package stacks.exercises;

import java.util.Stack;
import models.Person;

public class StackEjemplos {

    private int[] stack = new int[10];
    private int size = 0;

    public StackEjemplos() {
        runStackEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }

    private void runStackEjemplo1() {
        System.out.println("E1 - Stack con arreglo");

        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        System.out.println("Top: " + stack[size - 1]);

        int value = stack[--size];

        System.out.println("Saque -> " + value);
        System.out.println("New Top -> " + stack[size - 1]);
        System.out.println("Size -> " + size);
        System.out.println("Capacity -> " + stack.length);

        for (int i = size - 1; i >= 0; i--) {
            System.out.println(stack[i]);
        }

        System.out.println("Tamaño de la pila: " + size);
    }

    private void runEjemplo2() {
        System.out.println("\nE2 -> Stack de Java");

        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamaño\t" + stack.size());
        System.out.println("Top\t" + stack.peek());
        System.out.println("Pila\t" + stack);

        int value = stack.pop();

        System.out.println("Saque -> " + value);
        System.out.println("New Top -> " + stack.peek());
        System.out.println("Size -> " + stack.size());
        System.out.println("Esta vacia -> " + stack.isEmpty());
    }

    private void runEjemplo3() {
        System.out.println("\nE3 -> Stack de Objetos");

        Stack<Person> stack = new Stack<>();

        stack.push(new Person(1, "Juan", 20));
        stack.push(new Person(2, "Maria", 22));
        stack.push(new Person(3, "Ana", 24));
        stack.push(new Person(4, "Pedro", 25));
        stack.push(new Person(5, "Juan", 30));

        System.out.println("Pila\t" + stack);

        Person p = stack.pop();
        stack.pop();

        System.out.println(stack.pop());

        Person p2 = stack.peek();

        stack.push(p);

        System.out.println("Tamaño\t" + stack.size());
    }

    private void runEjemplo4() {
        System.out.println("\nE4 -> Validador");

        String c = "(()[])";

        System.out.println(c + " -> " + (validar(c) ? "TRUE" : "FALSE"));
    }

    private boolean validar(String c) {
        Stack<Character> s = new Stack<>();

        for (char l : c.toCharArray()) {

            if (l == '(' || l == '[' || l == '{') {
                s.push(l);
            }

            if (l == ')' || l == ']' || l == '}') {

                if (s.isEmpty()) {
                    return false;
                }

                char u = s.pop();

                if (l == ')' && u == '(') {
                    continue;
                }

                if (l == ']' && u == '[') {
                    continue;
                }

                if (l == '}' && u == '{') {
                    continue;
                }

                return false;
            }
        }

        return s.isEmpty();
    }

    public static void main(String[] args) {
        new StackEjemplos();
    }
}
