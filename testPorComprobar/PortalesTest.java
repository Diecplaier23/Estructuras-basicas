import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PortalesTest {

    @Test
    void repartir() {
        ArrayList<Integer> portalesAVisitar = new ArrayList<>(Arrays.asList(2, 4));
        assertEquals(new ArrayList<>(List.of(2, 4)), Portales.repartir(0, portalesAVisitar));

        portalesAVisitar = new ArrayList<>((Arrays.asList(2, 5, 1)));
        assertEquals(new ArrayList<>(List.of(2, 1, 5)), Portales.repartir(3, portalesAVisitar));

        portalesAVisitar = new ArrayList<>((Arrays.asList(2, 4, 7)));
        assertEquals(new ArrayList<>(List.of(4, 2, 7)), Portales.repartir(3, portalesAVisitar));
    }
}