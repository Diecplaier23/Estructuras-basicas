import java.io.BufferedInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Pendientes {
    public static final String R = "\u001B[31m";  // Rojo
    public static final String V = "\u001B[32m";  // Verde
    public static final String B = "\u001B[97m";  // Blanco
    public static final String C = "\u001B[36m";  // Cian
    public static final String A = "\u001B[33m";  // Amarillo
    public static final String CC = "\u001B[96m";// Cian claro
    public static final String RS = "\u001B[0m";//Reiniciar
    public static final String I = "\u001B[3m"; // Cursiva
    public static final String N = "\u001B[1m";// Restablece el color original
    public static int parejasDePendientes(int[] pendientes) {
        Map<Integer, Integer> cantidades = new HashMap<>();
        for (int pendiente : pendientes) {
            cantidades.put(pendiente, cantidades.getOrDefault(pendiente, 0) + 1);
        }

        return contarParejas(cantidades);
    }

    public static void main(String[] args) throws IOException {
        FastInput input = new FastInput();
        StringBuilder salida = new StringBuilder();
        int cantidad;
        while ((cantidad = input.nextInt()) > 0) {
            Map<Integer, Integer> frecuencias = new HashMap<>();
            for (int i = 0; i < cantidad; i++) {
                int pendiente = input.nextInt();
                frecuencias.put(pendiente, frecuencias.getOrDefault(pendiente, 0) + 1);
            }

            salida.append(contarParejas(frecuencias)).append('\n');
        }
        System.out.print(salida);
    }

    private static int contarParejas(Map<Integer, Integer> frecuencias) {
        int parejas = 0;
        for (int frecuencia : frecuencias.values()) {
            parejas += frecuencia / 2;
        }
        return parejas;
    }

    private static class FastInput {
        private final BufferedInputStream input = new BufferedInputStream(System.in);

        private int nextInt() throws IOException {
            int character;
            do {
                character = input.read();
            } while (character <= ' ' && character != -1);

            if (character == -1) {
                return -1;
            }

            int number = 0;
            while (character > ' ') {
                number = number * 10 + character - '0';
                character = input.read();
            }
            return number;
        }
    }
}
