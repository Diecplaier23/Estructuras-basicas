import java.util.HashMap;
import java.util.Map;

public class Frequency {
    public static final String R = "\u001B[31m";  // Rojo
    public static final String V = "\u001B[32m";  // Verde
    public static final String B = "\u001B[97m";  // Blanco
    public static final String C = "\u001B[36m";  // Cian
    public static final String A = "\u001B[33m";  // Amarillo
    public static final String CC = "\u001B[96m";// Cian claro
    public static final String RS = "\u001B[0m";//Reiniciar
    public static final String I = "\u001B[3m"; // Cursiva
    public static final String N = "\u001B[1m";// Restablece el color original

    public static void main(String[] args) {
        String[] palabras = {"uno", "dos", "tres", "dos", "tres", "tres"};

        Map<String, Integer> numero = frequency(palabras);
        System.out.println(V + numero + RS);
    }

    public static Map<String, Integer> frequency(String[] palabras) {
        Map<String, Integer> numero = new HashMap<>();
        for (String palabra : palabras) {
            if (numero.containsKey(palabra)) {
                numero.put(palabra, numero.get(palabra) + 1);
            } else {
                numero.put(palabra, 1);
            }
        }
        return numero;
    }
}
