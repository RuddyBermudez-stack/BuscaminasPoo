package modelo;

import excepciones.CasillaYaDescubiertaException;

/**
 * Subclase de Casilla que representa una mina.
 */
public class CasillaMina extends Casilla {

    private static final long serialVersionUID = 1L;

    public CasillaMina(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public boolean revelar() throws CasillaYaDescubiertaException {
        if (isDescubierta()) {
            throw new CasillaYaDescubiertaException("La casilla con mina ya fue descubierta.");
        }
        setMarcada(false);
        setDescubierta(true);
        return true; // Indica que se detono una mina (derrota)
    }
}
