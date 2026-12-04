package controlador;

import excepciones.CasillaYaDescubiertaException;
import excepciones.CoordenadaInvalidaException;
import modelo.EstadoJuego;
import modelo.Tablero;
import persistencia.GestorArchivo;
import vista.VistaConsola;

//-----------Controlador MVC-----------
//conecta la vista con el modelo y maneja el bucle del juego
public class JuegoControlador {

    private Tablero tablero;
    private final VistaConsola vista;
    private final GestorArchivo gestor = new GestorArchivo();

    public JuegoControlador(Tablero tablero, VistaConsola vista) {
        this.tablero = tablero;
        this.vista = vista;
    }

    // Pregunta si se quiere continuar una partida guardada y arranca el juego
    public void iniciar() {
        if (gestor.existePartida()) {
            String resp = vista.pedirTexto("Hay una partida guardada. ¿Continuar? (s/n): ");
            if (resp.equalsIgnoreCase("s")) {
                try {
                    tablero = gestor.cargar();
                    vista.mostrarMensaje("Partida cargada.");
                } catch (Exception e) {
                    vista.mostrarMensaje("No se pudo cargar: " + e.getMessage());
                }
            }
        }
        jugar();
    }

    private void jugar() {
        vista.mostrarMenu();
        while (tablero.getEstado() == EstadoJuego.EN_JUEGO) {
            vista.mostrarTablero(tablero);
            String comando = vista.pedirComando();
            if (comando.equals("S")) {
                vista.mostrarMensaje("Saliste del juego.");
                return;
            }
            procesar(comando);
        }
        vista.mostrarTablero(tablero);
        if (tablero.getEstado() == EstadoJuego.HAS_GANADO) {
            vista.mostrarMensaje("¡Ganaste! Descubriste todas las casillas seguras.");
        } else {
            vista.mostrarMensaje("¡Boom! Pisaste una mina. Perdiste.");
        }
    }

    private void procesar(String comando) {
        try {
            if (comando.equals("G")) {
                gestor.guardar(tablero);
                vista.mostrarMensaje("Partida guardada.");
            } else if (comando.startsWith("F ")) {
                int[] pos = convertir(comando.substring(2).trim());
                tablero.alternarMarca(pos[0], pos[1]);
            } else {
                int[] pos = convertir(comando);
                tablero.descubrir(pos[0], pos[1]);
            }
        } catch (CoordenadaInvalidaException | CasillaYaDescubiertaException e) {
            vista.mostrarMensaje("Error: " + e.getMessage());
        } catch (Exception e) {
            vista.mostrarMensaje("Error inesperado: " + e.getMessage());
        }
    }

    // Convierte "A5" en {fila, columna} = {0, 4}
    private int[] convertir(String texto) throws CoordenadaInvalidaException {
        if (texto.length() < 2 || texto.length() > 3) {
            throw new CoordenadaInvalidaException("Formato inválido. Usa letra + número, ej. A5.");
        }
        int fila = texto.charAt(0) - 'A';
        int columna;
        try {
            columna = Integer.parseInt(texto.substring(1)) - 1;
        } catch (NumberFormatException e) {
            throw new CoordenadaInvalidaException("Formato inválido. Usa letra + número, ej. A5.");
        }
        return new int[] {fila, columna};
    }
}