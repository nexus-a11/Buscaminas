package modelo;

import java.io.Serializable;
import excepciones.CasillaYaDescubiertaException;

//Clase base abstracta de una casilla del tablero
//Las subclases definen si es mina o casilla segura (polimorfismo)
public abstract class Casilla implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int fila;
    private final int columna;
    private boolean descubierta;
    private boolean marcada;

    protected Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    //Si la casilla contiene una mina
    public abstract boolean esMina();

    // El símbolo que se dibuja en consola según el estado actual
    public abstract String getSimbolo();

    
    //------Descubre la casilla------
    //@throws CasillaYaDescubiertaException si ya estaba descubierta
    public void descubrir() throws CasillaYaDescubiertaException {
        if (descubierta) {
            throw new CasillaYaDescubiertaException(
                "La casilla " + (char) ('A' + fila) + (columna + 1) + " ya fue descubierta.");
        }
        descubierta = true;
        marcada = false;
    }

    // Pone o quita la marca de "posible mina" (solo si no está descubierta)
    public void alternarMarca() {
        if (!descubierta) {
            marcada = !marcada;
        }
    }

    public int getFila() { return fila; }
    public int getColumna() { return columna; }
    public boolean isDescubierta() { return descubierta; }
    public boolean isMarcada() { return marcada; }
}