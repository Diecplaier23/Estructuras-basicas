import java.util.Scanner;

public class Aritmetrica {
    public static final String R = "\u001B[31m";  // Rojo
    public static final String V = "\u001B[32m";  // Verde
    public static final String A = "\u001B[33m";  // Amarillo
    public static final String RS = "\u001B[0m";  // Reiniciar
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(V + "Introduce una expresion aritmetica:" + RS);
        String expresion = sc.nextLine();
        try {
            int resultado = evaluar(expresion);
            System.out.println(V + "El resultado es: " + resultado + RS);
        } catch (IllegalArgumentException e) {
            System.out.println(R + "ERROR! " + e.getMessage() + RS);
        }
    }
    public static int evaluar(String expresion) {
        if (expresion == null || expresion.trim().isEmpty()) {
            throw new IllegalArgumentException("Expresion vacia.");
        }
        Parser parser = new Parser(expresion);
        int resultado = parser.expresion();
        if (!parser.fin()) {
            throw new IllegalArgumentException("Expresion incorrecta.");
        }
        return resultado;
    }
    static class Parser {
        private String expresion;
        private int posicion;

        public Parser(String expresion) {
            this.expresion = expresion;
            this.posicion = 0;
        }
        // Sumas y restas
        public int expresion() {
            int num1 = termino();
            while (true) {
                espacios();
                if (fin()) {
                    return num1;
                }
                char operador = expresion.charAt(posicion);
                if (operador == '+') {
                    posicion++;
                    int num2 = termino();
                    num1 = num1 + num2;
                } else if (operador == '-') {
                    posicion++;
                    int num2 = termino();
                    num1 = num1 - num2;
                } else {
                    return num1;
                }
            }
        }
        // Multiplicaciones y divisiones
        public int termino() {
            int num1 = unario();
            while (true) {
                espacios();
                if (fin()) {
                    return num1;
                }
                char operador = expresion.charAt(posicion);
                if (operador == '*') {
                    posicion++;
                    int num2 = unario();
                    num1 = num1 * num2;
                } else if (operador == '/') {
                    posicion++;
                    int num2 = unario();
                    if (num2 == 0) {
                        throw new IllegalArgumentException("Division entre cero.");
                    }
                    num1 = num1 / num2;
                } else {
                    return num1;
                }
            }
        }
        // Signos unarios (+ y -)
        public int unario() {
            espacios();
            if (!fin() && expresion.charAt(posicion) == '-') {
                posicion++;
                return -unario();
            }
            if (!fin() && expresion.charAt(posicion) == '+') {
                posicion++;
                return unario();
            }
            return numero();
        }
        // Numeros y parentesis
        public int numero() {
            espacios();
            if (fin()) {
                throw new IllegalArgumentException("Falta un numero.");
            }
            char actual = expresion.charAt(posicion);
            if (actual == '(') {
                posicion++;
                int resultado = expresion();
                espacios();
                if (fin() || expresion.charAt(posicion) != ')') {
                    throw new IllegalArgumentException("Falta cerrar un parentesis.");
                }
                posicion++;
                return resultado;
            }
            if (Character.isDigit(actual)) {
                int inicio = posicion;
                while (!fin() && Character.isDigit(expresion.charAt(posicion))) {
                    posicion++;
                }
                try {
                    return Integer.parseInt(expresion.substring(inicio, posicion));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Numero fuera de rango.");
                }
            }
            throw new IllegalArgumentException("Elemento no valido.");
        }
        // Ignorar espacios
        public void espacios() {

            while (!fin() && Character.isWhitespace(expresion.charAt(posicion))) {
                posicion++;
            }
        }
        // Comprobar final de expresion
        public boolean fin() {
            return posicion >= expresion.length();
        }
    }
}
