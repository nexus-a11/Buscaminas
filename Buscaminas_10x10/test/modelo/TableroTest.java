package modelo;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import excepciones.CasillaYaDescubiertaException;
import excepciones.CoordenadaInvalidaException;

//-------------Pruebas unitarias del Tablero (TDD)-------------
class TableroTest {

    private Tablero tablero;

    @BeforeEach
    void preparar() {
        // Semilla fija: el tablero es siempre el mismo en cada ejecucion
        tablero = new Tablero(new Random(42));
    }

    @Test
    void elTableroTieneExactamente10Minas() {
        assertEquals(Tablero.MINAS, tablero.contarMinas());
    }

    @Test
    void elConteoDeAdyacentesEsCorrecto() throws Exception {
        for (int f = 0; f < Tablero.TAMANIO; f++) {
            for (int c = 0; c < Tablero.TAMANIO; c++) {
                Casilla casilla = tablero.getCasilla(f, c);
                if (!casilla.esMina()) {
                    int esperado = minasAlrededor(f, c);
                    assertEquals(esperado, ((CasillaSegura) casilla).getMinasAdyacentes());
                }
            }
        }
    }

    @Test
    void descubrirUnaMinaProvocaDerrota() throws Exception {
        int[] mina = buscarMina();
        tablero.descubrir(mina[0], mina[1]);
        assertEquals(EstadoJuego.HAS_PERDIDO, tablero.getEstado());
    }

    @Test
    void descubrirTodasLasSegurasProvocaVictoria() throws Exception {
        for (int f = 0; f < Tablero.TAMANIO; f++) {
            for (int c = 0; c < Tablero.TAMANIO; c++) {
                if (!tablero.getCasilla(f, c).esMina()
                        && !tablero.getCasilla(f, c).isDescubierta()) {
                    tablero.descubrir(f, c);
                }
            }
        }
        assertEquals(EstadoJuego.HAS_GANADO, tablero.getEstado());
    }

    @Test
    void descubrirDosVecesLaMismaCasillaLanzaExcepcion() throws Exception {
        int[] segura = buscarSeguraConNumero();
        tablero.descubrir(segura[0], segura[1]);
        assertThrows(CasillaYaDescubiertaException.class,
                () -> tablero.descubrir(segura[0], segura[1]));
    }

    @Test
    void laCascadaRevelaCasillasVacias() throws Exception {
        int[] vacia = buscarSeguraVacia();
        tablero.descubrir(vacia[0], vacia[1]);
        int descubiertas = 0;
        for (int f = 0; f < Tablero.TAMANIO; f++) {
            for (int c = 0; c < Tablero.TAMANIO; c++) {
                if (tablero.getCasilla(f, c).isDescubierta()) descubiertas++;
            }
        }
        assertTrue(descubiertas > 1, "La cascada debería revelar más de una casilla");
    }

    @Test
    void unaCoordenadaFueraDelTableroLanzaExcepcion() {
        assertThrows(CoordenadaInvalidaException.class, () -> tablero.descubrir(10, 0));
        assertThrows(CoordenadaInvalidaException.class, () -> tablero.descubrir(0, -1));
    }

    @Test
    void unaCasillaMarcadaNoSeDescubre() throws Exception {
        int[] segura = buscarSeguraConNumero();
        tablero.alternarMarca(segura[0], segura[1]);
        tablero.descubrir(segura[0], segura[1]);
        assertFalse(tablero.getCasilla(segura[0], segura[1]).isDescubierta());
    }

    // ---------- MEtodos auxiliares ----------

    private int minasAlrededor(int f, int c) throws Exception {
        int total = 0;
        for (int df = -1; df <= 1; df++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nf = f + df, nc = c + dc;
                boolean dentro = nf >= 0 && nf < Tablero.TAMANIO && nc >= 0 && nc < Tablero.TAMANIO;
                if ((df != 0 || dc != 0) && dentro && tablero.getCasilla(nf, nc).esMina()) {
                    total++;
                }
            }
        }
        return total;
    }

    private int[] buscarMina() throws Exception {
        for (int f = 0; f < Tablero.TAMANIO; f++)
            for (int c = 0; c < Tablero.TAMANIO; c++)
                if (tablero.getCasilla(f, c).esMina()) return new int[] {f, c};
        throw new IllegalStateException("No hay minas");
    }

    private int[] buscarSeguraConNumero() throws Exception {
        for (int f = 0; f < Tablero.TAMANIO; f++)
            for (int c = 0; c < Tablero.TAMANIO; c++) {
                Casilla x = tablero.getCasilla(f, c);
                if (!x.esMina() && ((CasillaSegura) x).getMinasAdyacentes() > 0)
                    return new int[] {f, c};
            }
        throw new IllegalStateException("No hay casilla con número");
    }

    private int[] buscarSeguraVacia() throws Exception {
        for (int f = 0; f < Tablero.TAMANIO; f++)
            for (int c = 0; c < Tablero.TAMANIO; c++) {
                Casilla x = tablero.getCasilla(f, c);
                if (!x.esMina() && ((CasillaSegura) x).getMinasAdyacentes() == 0)
                    return new int[] {f, c};
            }
        throw new IllegalStateException("No hay casilla vacía");
    }
}