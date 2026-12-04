package modelo;

import java.io.Serializable;
import java.util.Random;
import excepciones.CasillaYaDescubiertaException;
import excepciones.CoordenadaInvalidaException;


 //Tablero de 10x10 con 10 minas. Contiene la lógica del juego
 //colocar minas, contar adyacentes, descubrir (con cascada) y marcar.

public class Tablero implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final int TAMANIO = 10;
    public static final int MINAS = 10;

    private final Casilla[][] casillas = new Casilla[TAMANIO][TAMANIO];
    private EstadoJuego estado = EstadoJuego.EN_JUEGO;

    // Crea un tablero con minas al azar
    public Tablero() {
        this(new Random());
    }

    // Constructor con Random inyectable (útil para pruebas con semilla fija)
    public Tablero(Random random) {
        boolean[][] minas = generarMinas(random);
        construirCasillas(minas);
    }

    private boolean[][] generarMinas(Random random) {
        boolean[][] minas = new boolean[TAMANIO][TAMANIO];
        int colocadas = 0;
        while (colocadas < MINAS) {
            int f = random.nextInt(TAMANIO);
            int c = random.nextInt(TAMANIO);
            if (!minas[f][c]) {
                minas[f][c] = true;
                colocadas++;
            }
        }
        return minas;
    }

    private void construirCasillas(boolean[][] minas) {
        for (int f = 0; f < TAMANIO; f++) {
            for (int c = 0; c < TAMANIO; c++) {
                casillas[f][c] = minas[f][c]
                    ? new CasillaMina(f, c)
                    : new CasillaSegura(f, c, contarAdyacentes(minas, f, c));
            }
        }
    }

    private int contarAdyacentes(boolean[][] minas, int f, int c) {
        int total = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nf = f + df, nc = c + dc;
                if ((df != 0 || dc != 0) && estaDentro(nf, nc) && minas[nf][nc]) {
                    total++;
                }
            }
        }
        return total;
    }

    private boolean estaDentro(int f, int c) {
        return f >= 0 && f < TAMANIO && c >= 0 && c < TAMANIO;
    }

    private void validar(int f, int c) throws CoordenadaInvalidaException {
        if (!estaDentro(f, c)) {
            throw new CoordenadaInvalidaException("Coordenada fuera del tablero.");
        }
    }

     //Descubre una casilla. Si es vacía (0 minas alrededor) revela en cascada
     //Actualiza el estado del juego (derrota o victoria)
     
    public void descubrir(int f, int c)
            throws CoordenadaInvalidaException, CasillaYaDescubiertaException {
        validar(f, c);
        Casilla casilla = casillas[f][c];
        if (casilla.isMarcada()) {
            return; // la casilla marcada no se descubre por algun accidente
        }
        casilla.descubrir();

        if (casilla.esMina()) {
            estado = EstadoJuego.HAS_PERDIDO;
            revelarMinas();
            return;
        }
        if (((CasillaSegura) casilla).getMinasAdyacentes() == 0) {
            revelarCascada(f, c);
        }
        if (todasSegurasDescubiertas()) {
            estado = EstadoJuego.HAS_GANADO;
        }
    }

    private void revelarCascada(int f, int c) {
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nf = f + df, nc = c + dc;
                if (!estaDentro(nf, nc)) continue;
                Casilla vecina = casillas[nf][nc];
                if (vecina.isDescubierta() || vecina.isMarcada() || vecina.esMina()) continue;
                try {
                    vecina.descubrir();
                } catch (CasillaYaDescubiertaException e) {
                    continue; // ya filtrada arriba; no debería pasar
                }
                if (((CasillaSegura) vecina).getMinasAdyacentes() == 0) {
                    revelarCascada(nf, nc);
                }
            }
        }
    }

    //Marca o desmarca la casilla como posible mina
    public void alternarMarca(int f, int c) throws CoordenadaInvalidaException {
        validar(f, c);
        casillas[f][c].alternarMarca();
    }

    private void revelarMinas() {
        for (Casilla[] fila : casillas) {
            for (Casilla casilla : fila) {
                if (casilla.esMina() && !casilla.isDescubierta()) {
                    try {
                        casilla.descubrir();
                    } catch (CasillaYaDescubiertaException e) {
                        // no ocurre: se verificó que no estaba descubierta
                    }
                }
            }
        }
    }

    public boolean todasSegurasDescubiertas() {
        for (Casilla[] fila : casillas) {
            for (Casilla casilla : fila) {
                if (!casilla.esMina() && !casilla.isDescubierta()) return false;
            }
        }
        return true;
    }

    public int contarMinas() {
        int total = 0;
        for (Casilla[] fila : casillas) {
            for (Casilla casilla : fila) {
                if (casilla.esMina()) total++;
            }
        }
        return total;
    }

    public Casilla getCasilla(int f, int c) throws CoordenadaInvalidaException {
        validar(f, c);
        return casillas[f][c];
    }

    public EstadoJuego getEstado() { return estado; }
}