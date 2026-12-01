import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class PotitosTest {

    @Test
    @DisplayName("Sólo una lista de síes y noes")
    void testUnaSolaLista() {
        List<List<String>> si = new ArrayList<>();
        List<List<String>> no = new ArrayList<>();
        Set<String> noGusta;

        List<String> lista;
        lista = new ArrayList<>(Arrays.asList("patata", "puerro", "guisantes", "pollo"));
        no.add(lista);

        lista = new ArrayList<>(Arrays.asList("tomate", "zanahoria", "puerro", "pollo", "calabacín", "arroz"));
        si.add(lista);

        noGusta = Potitos.noLeGusta(si, no);
        assertEquals(new HashSet<>(Set.of("patata", "guisantes")), noGusta);

    }

    @Test
    @DisplayName("Dos listas de noes")
    void testDosListasNoes() {
        List<List<String>> si = new ArrayList<>();
        List<List<String>> no = new ArrayList<>();
        Set<String> noGusta;
        List<String> lista;

        lista = new ArrayList<>(Arrays.asList("tomate", "zanahoria", "pollo", "calabacín", "arroz"));
        si.add(lista);

        lista = new ArrayList<>(Arrays.asList("tomate",  "ternera", "puerro"));
        no.add(lista);

        lista = new ArrayList<>(Arrays.asList("tomate",  "pollo", "calabacín", "ternera"));
        no.add(lista);

        noGusta = Potitos.noLeGusta(si, no);
        assertEquals(new HashSet<>(Set.of("puerro", "ternera")), noGusta);
    }

    @Test
    @DisplayName("Dos listas de síes")
    void testDosListasSies() {
        List<List<String>> si = new ArrayList<>();
        List<List<String>> no = new ArrayList<>();
        Set<String> noGusta;
        List<String> lista;

        lista = new ArrayList<>(Arrays.asList("tomate", "zanahoria", "pollo", "calabacín", "arroz"));
        si.add(lista);

        lista = new ArrayList<>(Arrays.asList("puerro", "lechuga"));
        si.add(lista);

        lista = new ArrayList<>(Arrays.asList("tomate",  "ternera", "puerro"));
        no.add(lista);


        noGusta = Potitos.noLeGusta(si, no);
        assertEquals(new HashSet<>(Set.of("ternera")), noGusta);
    }

    @Test
    @DisplayName("Sin lista de síes")
    void testListaSiesVacia() {
        List<List<String>> si = new ArrayList<>();
        List<List<String>> no = new ArrayList<>();
        Set<String> noGusta;
        List<String> lista;

        lista = new ArrayList<>(Arrays.asList("tomate",  "ternera", "puerro"));
        no.add(lista);

        noGusta = Potitos.noLeGusta(si, no);
        assertEquals(new HashSet<>(Set.of("tomate",  "ternera", "puerro")), noGusta);
    }

    @Test
    @DisplayName("Sin lista de noes")
    void testListaNoesVacia() {
        List<List<String>> si = new ArrayList<>();
        List<List<String>> no = new ArrayList<>();
        Set<String> noGusta;
        List<String> lista;

        lista = new ArrayList<>(Arrays.asList("tomate",  "ternera", "puerro"));
        si.add(lista);

        noGusta = Potitos.noLeGusta(si, no);
        assertEquals(new HashSet<String>(), noGusta);
    }
}