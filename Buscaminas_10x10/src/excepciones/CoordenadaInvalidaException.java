package excepciones;

//Se lanza cuando la coordenada ingresada no existe en el tablero (ej. Z99)
public class CoordenadaInvalidaException extends Exception {
    private static final long serialVersionUID = 1L;

    public CoordenadaInvalidaException(String mensaje) {
        super(mensaje);
    }
}