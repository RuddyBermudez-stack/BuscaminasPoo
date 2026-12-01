package modelo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import excepciones.CasillaYaDescubiertaException;

class CasillaTest {

    @Test
    void descubrirCasillaSeguraLaMarcaComoDescubierta() throws CasillaYaDescubiertaException {
        Casilla casilla = new CasillaSegura(0, 0);
        boolean esMina = casilla.revelar();

        assertFalse(esMina);
        assertTrue(casilla.isDescubierta());
    }

    @Test
    void descubrirCasillaMinaRetornaTrue() throws CasillaYaDescubiertaException {
        Casilla mina = new CasillaMina(1, 2);
        boolean esMina = mina.revelar();

        assertTrue(esMina);
        assertTrue(mina.isDescubierta());
    }

    @Test
    void revelarCasillaYaDescubiertaLanzaExcepcion() throws CasillaYaDescubiertaException {
        Casilla casilla = new CasillaSegura(0, 1);
        casilla.revelar();

        assertThrows(CasillaYaDescubiertaException.class, casilla::revelar);
    }

    @Test
    void marcarAlternaEstadoSiNoEstaDescubierta() {
        Casilla casilla = new CasillaSegura(2, 2);
        casilla.marcar();
        assertTrue(casilla.isMarcada());

        casilla.marcar();
        assertFalse(casilla.isMarcada());
    }
}
