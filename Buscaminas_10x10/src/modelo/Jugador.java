package modelo;

import java.io.Serializable;

// Representa al jugador y cuenta sus jugadas.
public class Jugador implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String nombre;
    private int jugadas;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }

    public void registrarJugada() { jugadas++; }

    public String getNombre() { return nombre; }
    public int getJugadas() { return jugadas; }
}