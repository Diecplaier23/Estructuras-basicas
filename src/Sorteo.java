
import java.util.HashMap;
import java.util.Map;

public class Sorteo {
    public static final String R = "\u001B[31m";  // Rojo
    public static final String V = "\u001B[32m";  // Verde
    public static final String B = "\u001B[97m";  // Blanco
    public static final String C = "\u001B[36m";  // Cian
    public static final String A = "\u001B[33m";  // Amarillo
    public static final String CC = "\u001B[96m"; // Cian claro
    public static final String RS = "\u001B[0m";  // Reiniciar
    public static final String I = "\u001B[3m";   // Cursiva
    public static final String N = "\u001B[1m";   // Negrita

    public static void main(String[] args) {
        String[] numeros = {"58975", "25894", "52985", "98598"};
        Map<Integer, Integer> numero = terminaciones(numeros);
        System.out.println(V + numero + RS);
    }

    public static Map<Integer, Integer> terminaciones(String[] numeros) {
        Map<Integer, Integer> terminaciones = new HashMap<>();
        for (String numero : numeros) {
            int terminacion = Integer.parseInt(numero.substring(numero.length() - 1));
            terminaciones.put(terminacion, terminaciones.getOrDefault(terminacion, 0) + 1);

        }
        return terminaciones;
    }

}
