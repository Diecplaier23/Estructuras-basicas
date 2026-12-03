import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AritmetricaTest {

    @Test
    void respetaPrioridadYParentesis() {
        assertEquals(14, Aritmetrica.evaluar("2 + 3 * 4"));
        assertEquals(20, Aritmetrica.evaluar("(2 + 3) * 4"));
        assertEquals(6, Aritmetrica.evaluar("24 / 2 / 2"));
    }

    @Test
    void admiteSignosUnarios() {
        assertEquals(-10, Aritmetrica.evaluar("-(2 + 3) * 2"));
        assertEquals(5, Aritmetrica.evaluar("7 + -2"));
    }

    @Test
    void rechazaExpresionesIncompletas() {
        assertThrows(IllegalArgumentException.class, () -> Aritmetrica.evaluar("2 +"));
        assertThrows(IllegalArgumentException.class, () -> Aritmetrica.evaluar("(2 + 3"));
    }
}
