package modelo;

import java.io.Serializable;
import java.util.Random;
import excepciones.CasillaYaDescubiertaException;

/**
 * Representa el tablero de 10x10 del juego Buscaminas y gestiona su logica.
 */
public class Tablero implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int FILAS = 10;
    public static final int COLUMNAS = 10;
    public static final int TOTAL_MINAS = 10;

    private Casilla[][] casillas;
    private int totalMinas;

    public Tablero() {
        this.casillas = new Casilla[FILAS][COLUMNAS];
        this.totalMinas = TOTAL_MINAS;
        inicializarTablero();
    }

    public int getFilas() {
        return FILAS;
    }

    public int getColumnas() {
        return COLUMNAS;
    }

    public int getTotalMinas() {
        return totalMinas;
    }

    public Casilla getCasilla(int fila, int columna) {
        return casillas[fila][columna];
    }

    /**
     * Inicializa el tablero con casillas seguras, coloca las minas al azar
     * y calcula las minas adyacentes de cada casilla.
     */
    public final void inicializarTablero() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                casillas[f][c] = new CasillaSegura(f, c);
            }
        }
        colocarMinasAleatorias();
        calcularMinasAdyacentes();
    }

    /**
     * Coloca exactamente TOTAL_MINAS minas en posiciones aleatorias distintas.
     */
    public void colocarMinasAleatorias() {
        Random random = new Random();
        int minasColocadas = 0;

        while (minasColocadas < totalMinas) {
            int f = random.nextInt(FILAS);
            int c = random.nextInt(COLUMNAS);

            if (!(casillas[f][c] instanceof CasillaMina)) {
                casillas[f][c] = new CasillaMina(f, c);
                minasColocadas++;
            }
        }
    }

    /**
     * Calcula cuantas minas hay alrededor de cada casilla segura (8 direcciones).
     */
    public void calcularMinasAdyacentes() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                if (!(casillas[f][c] instanceof CasillaMina)) {
                    int conteo = contarMinasVecinas(f, c);
                    casillas[f][c].setMinasAdyacentes(conteo);
                }
            }
        }
    }

    private int contarMinasVecinas(int fila, int columna) {
        int minas = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (esVecinoMina(fila + df, columna + dc, df == 0 && dc == 0)) {
                    minas++;
                }
            }
        }
        return minas;
    }

    private boolean esVecinoMina(int nf, int nc, boolean esLaMismaCasilla) {
        return !esLaMismaCasilla && esCoordenadaValida(nf, nc) && casillas[nf][nc] instanceof CasillaMina;
    }

    public boolean esCoordenadaValida(int fila, int columna) {
        return fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS;
    }

    /**
     * Descubre una casilla. Si es segura y tiene 0 minas adyacentes,
     * expande automaticamente las casillas vacias vecinas.
     * Retorna true si el jugador piso una mina.
     */
    public boolean descubrirCasilla(int fila, int columna) throws CasillaYaDescubiertaException {
        if (!esCoordenadaValida(fila, columna)) {
            throw new ArrayIndexOutOfBoundsException("Coordenada fuera del tablero.");
        }

        Casilla actual = casillas[fila][columna];
        boolean pisoMina = actual.revelar();

        if (!pisoMina && actual.getMinasAdyacentes() == 0) {
            expandirVacias(fila, columna);
        }

        return pisoMina;
    }

    private void expandirVacias(int fila, int columna) {
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (df == 0 && dc == 0) {
                    continue;
                }
                int nf = fila + df;
                int nc = columna + dc;
                if (esCoordenadaValida(nf, nc)) {
                    Casilla vecina = casillas[nf][nc];
                    if (!vecina.isDescubierta() && !(vecina instanceof CasillaMina)) {
                        try {
                            vecina.revelar();
                            if (vecina.getMinasAdyacentes() == 0) {
                                expandirVacias(nf, nc);
                            }
                        } catch (CasillaYaDescubiertaException e) {
                            // Ya descubierta, se ignora durante la expansion
                        }
                    }
                }
            }
        }
    }

    /**
     * Marca o desmarca una casilla no descubierta.
     */
    public void marcarCasilla(int fila, int columna) {
        if (!esCoordenadaValida(fila, columna)) {
            throw new ArrayIndexOutOfBoundsException("Coordenada fuera del tablero.");
        }
        casillas[fila][columna].marcar();
    }

    /**
     * Retorna true si todas las casillas seguras (no mina) ya fueron descubiertas.
     */
    public boolean esVictoria() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                Casilla actual = casillas[f][c];
                if (!(actual instanceof CasillaMina) && !actual.isDescubierta()) {
                    return false;
                }
            }
        }
        return true;
    }

    public int contarMinasTotales() {
        int contador = 0;
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                if (casillas[f][c] instanceof CasillaMina) {
                    contador++;
                }
            }
        }
        return contador;
    }

    /**
     * Metodo auxiliar para pruebas unitarias deterministas sin minas.
     */
    void prepararTableroSinMinasParaPrueba() {
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                casillas[f][c] = new CasillaSegura(f, c);
            }
        }
        calcularMinasAdyacentes();
    }
}
