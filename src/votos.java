import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class votos {
    public static final String R = "\u001B[31m";
    public static final String V = "\u001B[32m";
    public static final String B = "\u001B[97m";
    public static final String C = "\u001B[36m";
    public static final String A = "\u001B[33m";
    public static final String CC = "\u001B[96m";
    public static final String RS = "\u001B[0m";
    public static final String I = "\u001B[3m";
    public static final String N = "\u001B[1m";

    public static void main(String[] args) {
        String votos;
        Scanner input = new Scanner(System.in);
        System.out.print(V + "Introduce los votos de los alumnos:" + RS + "\n");
        votos = input.nextLine();
        String[] votos_normalizados = votos.replace("\"", "").trim().split("[,\\s]+");
        ArrayList<String> usadas = new ArrayList<>(List.of(votos_normalizados));

        HashMap<String, Integer> contador = new HashMap<>();

        for (String voto : usadas) {
            String nombre = voto.trim().toLowerCase();
            if (!nombre.isEmpty()) {
                contador.put(nombre, contador.getOrDefault(nombre, 0) + 1);
            }
        }

        ArrayList<Map.Entry<String, Integer>> resultados =
                new ArrayList<>(contador.entrySet());

        resultados.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        System.out.println("\n" + C + "RESULTADOS DE LAS VOTACIONES" + RS);
        int maxVotos = resultados.get(0).getValue();

        for (Map.Entry<String, Integer> resultado : resultados) {
            String candidato = resultado.getKey();
            int cantidad = resultado.getValue();
            System.out.println(A + candidato + RS + ": " + V + cantidad + RS + " votos");
        }

        System.out.println("\n" + CC + "GANADOR/ES:" + RS);
        for (Map.Entry<String, Integer> resultado : resultados) {
            if (resultado.getValue() == maxVotos) {
                System.out.println(V + resultado.getKey() + RS);
            }
        }
        if (resultados.size() > 1 &&
                resultados.get(0).getValue().equals(resultados.get(1).getValue())) {
            System.out.println(A + "¡Hay empate en el primer puesto!" + RS);
        } else {
            System.out.println(V + "¡Tenemos un ganador!" + RS);
        }
        input.close();
    }
}