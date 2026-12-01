package modelo;

import java.io.Serializable;

/**
 * Representa al jugador del Buscaminas.
 */
public class Jugador implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombre;

    public Jugador(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Jugador";
        } else {
            this.nombre = nombre.trim();
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre.trim();
        }
    }
}
