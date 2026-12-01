import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BotinTest {

    @Test
    void repartir() {
        Map<Integer, ArrayList<Integer>> reparto = new HashMap<>();
        reparto.put(0, new ArrayList<>(List.of(10, 50, 500)));

        reparto.put(1, new ArrayList<>(List.of(20, 200)));

        assertEquals(reparto, Botin.repartir(2, new int[]{10, 20, 50, 200, 500}));
    }

    @Test
    void repartirDos() {
        Map<Integer, ArrayList<Integer>> reparto = new HashMap<>();
        reparto.put(0, new ArrayList<>(List.of(50, 200, 50)));
        reparto.put(1, new ArrayList<>(List.of(20, 500)));
        reparto.put(2, new ArrayList<>(List.of(100, 10)));

        assertEquals(reparto, Botin.repartir(3, new int[]{50, 20, 100, 200, 500, 10, 50}));
    }
}