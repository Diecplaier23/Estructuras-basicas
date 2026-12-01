import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PendientesTest {

    @Test
    void cuantasParejasDePendientes() {
        assertAll(
                () -> assertEquals(4, Pendientes.parejasDePendientes(new int[]{1, 2, 1, 1, 2, 3, 2, 5, 7, 5, 11, 1})),
                () -> assertEquals(3, Pendientes.parejasDePendientes(new int[]{7, 7, 7, 5, 5, 9, 8, 8, 8}))
        );
    }
}