package controlador;

import static org.junit.jupiter.api.Assertions.*;
import java.util.InputMismatchException;
import org.junit.jupiter.api.Test;

class JuegoControladorTest {

    @Test
    void coordenadaValidaConvierteAIndices() {
        JuegoControlador controlador = new JuegoControlador();
        int[] indices = controlador.parsearCoordenada("A5");

        assertEquals(0, indices[0]);
        assertEquals(4, indices[1]);
    }

    @Test
    void coordenadaFueraDeRangoLanzaExcepcion() {
        JuegoControlador controlador = new JuegoControlador();

        assertThrows(ArrayIndexOutOfBoundsException.class, () -> controlador.parsearCoordenada("Z1"));
    }

    @Test
    void columnaNoNumericaLanzaExcepcion() {
        JuegoControlador controlador = new JuegoControlador();

        assertThrows(InputMismatchException.class, () -> controlador.parsearCoordenada("AXX"));
    }
}
