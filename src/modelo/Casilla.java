package modelo;

import java.io.Serializable;
import excepciones.CasillaYaDescubiertaException;

/**
 * Clase base abstracta que representa una casilla del tablero.
 * Implementa Serializable para permitir guardar y cargar partidas.
 */
public abstract class Casilla implements Revelable, Serializable {

    private static final long serialVersionUID = 1L;

    private int fila;
    private int columna;
    private boolean descubierta;
    private boolean marcada;
    private int minasAdyacentes;

    public Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.descubierta = false;
        this.marcada = false;
        this.minasAdyacentes = 0;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    public boolean isDescubierta() {
        return descubierta;
    }

    public void setDescubierta(boolean descubierta) {
        this.descubierta = descubierta;
    }

    public boolean isMarcada() {
        return marcada;
    }

    public void setMarcada(boolean marcada) {
        this.marcada = marcada;
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    public void setMinasAdyacentes(int minasAdyacentes) {
        this.minasAdyacentes = minasAdyacentes;
    }

    /**
     * Marca o desmarca la casilla solo si aun no ha sido descubierta.
     */
    @Override
    public void marcar() {
        if (!descubierta) {
            this.marcada = !this.marcada;
        }
    }

    /**
     * Metodo abstracto sobrescrito por las subclases (polimorfismo).
     * Retorna true si el jugador piso una mina (derrota), false en caso contrario.
     */
    @Override
    public abstract boolean revelar() throws CasillaYaDescubiertaException;
}
