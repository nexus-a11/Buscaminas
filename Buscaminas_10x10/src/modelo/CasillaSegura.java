package modelo;

//Casilla sin mina; guarda cuántas minas hay a su alrededor.
public class CasillaSegura extends Casilla {
    private static final long serialVersionUID = 1L;

    private final int minasAdyacentes;

    public CasillaSegura(int fila, int columna, int minasAdyacentes) {
        super(fila, columna);
        this.minasAdyacentes = minasAdyacentes;
    }

    @Override
    public boolean esMina() {
        return false;
    }

    public int getMinasAdyacentes() {
        return minasAdyacentes;
    }

    @Override
    public String getSimbolo() {
        if (!isDescubierta()) return isMarcada() ? "F" : "#";
        return minasAdyacentes == 0 ? "V" : String.valueOf(minasAdyacentes);
    }
}