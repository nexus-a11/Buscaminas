package controlador;

import excepciones.CoordenadaInvalidaException;
import modelo.Tablero;

/** Convierte texto como "A5" en {fila, columna} validando que esté en el tablero. */
public class ConversorCoordenada {

    private ConversorCoordenada() { }

    public static int[] convertir(String texto) throws CoordenadaInvalidaException {
        if (texto == null || texto.length() < 2 || texto.length() > 3) {
            throw new CoordenadaInvalidaException("Formato inválido. Usa letra + número, ej. A5.");
        }
        int fila = Character.toUpperCase(texto.charAt(0)) - 'A';
        int columna;
        try {
            columna = Integer.parseInt(texto.substring(1)) - 1;
        } catch (NumberFormatException e) {
            throw new CoordenadaInvalidaException("Formato inválido. Usa letra + número, ej. A5.");
        }
        if (fila < 0 || fila >= Tablero.TAMANIO || columna < 0 || columna >= Tablero.TAMANIO) {
            throw new CoordenadaInvalidaException("Coordenada fuera del tablero.");
        }
        return new int[] {fila, columna};
    }
}