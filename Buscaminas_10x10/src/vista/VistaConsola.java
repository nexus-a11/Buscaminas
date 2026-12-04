package vista;

import java.util.Scanner;
import modelo.Casilla;
import modelo.Tablero;

//---------Vista en consola-----------
//Dibuja el tablero y lee lo que escribe el jugador
public class VistaConsola {

    private final Scanner scanner = new Scanner(System.in);

    // Dibuja el tablero con encabezado 1 al 10 y filas de la A a la J.
    public void mostrarTablero(Tablero tablero) {
        StringBuilder sb = new StringBuilder("\n    ");
        for (int c = 1; c <= Tablero.TAMANIO; c++) {
            sb.append(String.format("%-3d", c));
        }
        sb.append("\n");
        for (int f = 0; f < Tablero.TAMANIO; f++) {
            sb.append(String.format("%-4s", (char) ('A' + f)));
            for (int c = 0; c < Tablero.TAMANIO; c++) {
                try {
                    Casilla casilla = tablero.getCasilla(f, c);
                    sb.append(String.format("%-3s", casilla.getSimbolo()));
                } catch (Exception e) {
                    sb.append("?  ");
                }
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }

    public void mostrarMenu() {
        System.out.println("Comandos:");
        System.out.println("  A5     -> descubrir la casilla A5");
        System.out.println("  F A5   -> marcar/desmarcar la casilla A5");
        System.out.println("  G      -> guardar partida");
        System.out.println("  S      -> salir");
    }

    public String pedirComando() {
        System.out.print("> ");
        return scanner.nextLine().trim().toUpperCase();
    }

    public String pedirTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}