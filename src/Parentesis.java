
import java.util.Scanner;
import java.util.Stack;

public class Parentesis {
    public static final String R = "\u001B[31m";  // Rojo
    public static final String V = "\u001B[32m";  // Verde
    public static final String B = "\u001B[97m";  // Blanco
    public static final String C = "\u001B[36m";  // Cian
    public static final String A = "\u001B[33m";  // Amarillo
    public static final String CC = "\u001B[96m"; // Cian claro
    public static final String RS = "\u001B[0m";   // Restablece el color

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(V + "Introduce una frase con parentesis para comprobar si esta bien o mal formatada: " + RS + "\n");
        String frase = sc.nextLine();

        if (esBalanceado(frase) == false) {
            System.out.print(R + "La frase no está bien parentizada" + RS + "\n");
        } else {
            System.out.print(V + "La frase está bien parentizada" + RS + "\n");
        }
    }

    public static boolean esBalanceado(String frase) {
        Stack<Character> pila = new Stack<>();
        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == '(' || frase.charAt(i) == '[' || frase.charAt(i) == '{') {
                pila.push(frase.charAt(i));

            } else if (frase.charAt(i) == ')' || frase.charAt(i) == ']' || frase.charAt(i) == '}') {

                // Hay un parentesis de cierre sin apertura
                if (pila.empty()) {
                    return false;
                }
                char ultimo = pila.pop();
                // Comprobamos que los parentesis coincidan
                if (frase.charAt(i) == ')' && ultimo != '(' ||
                        frase.charAt(i) == ']' && ultimo != '[' ||
                        frase.charAt(i) == '}' && ultimo != '{') {
                    return false;
                }
            }
        }
        // Todos los parentesis deben estar correctamente cerrados
        return pila.empty();
    }
}
