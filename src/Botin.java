import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Botin {
    public static final String R = "\u001B[31m";  // Rojo
    public static final String V = "\u001B[32m";  // Verde
    public static final String B = "\u001B[97m";  // Blanco
    public static final String C = "\u001B[36m";  // Cian
    public static final String A = "\u001B[33m";  // Amarillo
    public static final String CC = "\u001B[96m";// Cian claro
    public static final String RS = "\u001B[0m";//Reiniciar
    public static final String I = "\u001B[3m"; // Cursiva
    public static final String N = "\u001B[1m";// Restablece el color original
    public static void main(String[] args){
        int[] billetes ={10, 20, 50, 200, 500,50, 20, 100, 200, 500, 10, 50,50, 20, 100, 200, 500, 10, 50};
        int participantes=10;

        System.out.println(repartir(participantes, billetes));
    }
    public static Map<Integer,ArrayList<Integer>> repartir(int participantes, int[] billetes){
        Map<Integer, ArrayList<Integer>> reparto = new HashMap<>();
        for (int i = 0; i < participantes; i++) {
            reparto.put(i, new ArrayList<>());
        }
        for (int i = 0; i < billetes.length; i++) {
            int participante = i % participantes;
            reparto.get(participante).add(billetes[i]);
        }
        return reparto;
    }
}
