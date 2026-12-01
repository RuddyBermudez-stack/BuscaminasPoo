package modelo;

import excepciones.CasillaYaDescubiertaException;

/**
 * Define el comportamiento comun de elementos del tablero que pueden
 * revelarse o marcarse.
 */
public interface Revelable {
    boolean revelar() throws CasillaYaDescubiertaException;
    void marcar();
}
