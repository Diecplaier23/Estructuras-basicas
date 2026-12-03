import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CountCountries {
    public static final String R = "\u001B[31m";  // Rojo
    public static final String V = "\u001B[32m";  // Verde
    public static final String B = "\u001B[97m";  // Blanco
    public static final String C = "\u001B[36m";  // Cian
    public static final String A = "\u001B[33m";  // Amarillo
    public static final String CC = "\u001B[96m";// Cian claro
    public static final String RS = "\u001B[0m";//Reiniciar
    public static final String I = "\u001B[3m"; // Cursiva
    public static final String N = "\u001B[1m";// Restablece el color original

    public static Map<String, Integer> countCountries() throws IOException {
        HashMap<String, Integer> countries = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader("resources/Colfuturo-Seleccionados.csv"))) {
            reader.readLine();
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length > 6) {
                    String country = parts[6].trim();
                    if (!country.isEmpty()) {
                        countries.put(country, countries.getOrDefault(country, 0) + 1);
                    }
                }
            }
        }

        return countries;
    }

    public static void main(String[] args) {
        try {
            System.out.println(countCountries());
        } catch (IOException e) {
            System.out.println(R + "Error al leer el archivo: " + e.getMessage() + RS);
        }
    }
}
