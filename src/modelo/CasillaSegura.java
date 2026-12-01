package modelo;

import excepciones.CasillaYaDescubiertaException;

/**
 * Subclase de Casilla que no contiene mina.
 */
public class CasillaSegura extends Casilla {

    private static final long serialVersionUID = 1L;

    public CasillaSegura(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public boolean revelar() throws CasillaYaDescubiertaException {
        if (isDescubierta()) {
            throw new CasillaYaDescubiertaException("La casilla ya fue descubierta.");
        }
        setMarcada(false);
        setDescubierta(true);
        return false; // No es mina
    }
}
