package app;

import controlador.JuegoControlador;
import modelo.Tablero;
import vista.VistaConsola;

//----------Punto de entrada----------
//arma las piezas del MVC y arranca el juego
public class Main {
    public static void main(String[] args) {
        Tablero tablero = new Tablero();
        VistaConsola vista = new VistaConsola();
        JuegoControlador controlador = new JuegoControlador(tablero, vista);
        controlador.iniciar();
    }
}