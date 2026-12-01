package modelo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import excepciones.CasillaYaDescubiertaException;

class TableroTest {

    @Test
    void tableroTieneTamano10x10Y10Minas() {
        Tablero tablero = new Tablero();

        assertEquals(10, tablero.getFilas());
        assertEquals(10, tablero.getColumnas());
        assertEquals(10, tablero.contarMinasTotales());
    }

    @Test
    void descubrirCasillaVaciaExpandeVecinasSinMinas() throws CasillaYaDescubiertaException {
        Tablero tablero = new Tablero();
        tablero.prepararTableroSinMinasParaPrueba();

        // La casilla (0, 0) queda vacia (0 minas adyacentes) y debe expandirse
        boolean pisoMina = tablero.descubrirCasilla(0, 0);

        assertFalse(pisoMina);
        assertTrue(tablero.getCasilla(0, 0).isDescubierta());
        assertTrue(tablero.getCasilla(0, 1).isDescubierta());
        assertTrue(tablero.getCasilla(1, 0).isDescubierta());
        assertTrue(tablero.getCasilla(1, 1).isDescubierta());
    }

    @Test
    void victoriaCuandoTodasLasCasillasSegurasEstanDescubiertas() throws CasillaYaDescubiertaException {
        Tablero tablero = new Tablero();
        tablero.prepararTableroSinMinasParaPrueba();

        // Descubrir (0, 0) expande todas las casillas seguras en un tablero vacio
        tablero.descubrirCasilla(0, 0);

        assertTrue(tablero.esVictoria());
    }
}
