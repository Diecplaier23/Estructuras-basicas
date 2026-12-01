import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Anagrams {
    public static final String R = "\u001B[31m";  // Rojo
    public static final String V = "\u001B[32m";  // Verde
    public static final String B = "\u001B[97m";  // Blanco
    public static final String C = "\u001B[36m";  // Cian
    public static final String A = "\u001B[33m";  // Amarillo
    public static final String CC = "\u001B[96m"; // Cian claro
    public static final String RS = "\u001B[0m";   // Reiniciar
    public static final String I = "\u001B[3m";    // Cursiva
    public static final String N = "\u001B[1m";    // Negrita
    public static String anagrams(int minGroupSize) throws IOException {
        HashMap<String, List<String>> grupos = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("resources/spanish-dict.txt"))) {
            String palabra;
            while ((palabra = br.readLine()) != null) {
                palabra = palabra.trim();
                if (palabra.isEmpty()) continue;
                char[] letras = palabra.toCharArray();
                Arrays.sort(letras);
                String clave = new String(letras);
                grupos.computeIfAbsent(clave, k -> new ArrayList<>()).add(palabra);
            }
        }
        String resultado = "";
        for (List<String> lista : grupos.values()) {
            if (lista.size() >= minGroupSize) {
                resultado += lista.size() + ": " + lista + System.lineSeparator();
            }
        }
        return resultado;
    }
    public static void main(String[] args) {
        try {
            System.out.println(anagrams(2));
        } catch (IOException e) {
            System.out.println(R + "Error al leer el archivo: " + e.getMessage() + RS);
        }
    }
}
