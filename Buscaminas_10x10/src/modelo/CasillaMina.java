package modelo;

//Casilla que tiene una mina
public class CasillaMina extends Casilla {
    private static final long serialVersionUID = 1L;

    public CasillaMina(int fila, int columna) {
        super(fila, columna);
    }

    @Override
    public boolean esMina() {
        return true;
    }

    @Override
    public String getSimbolo() {
        if (isDescubierta()) return "X";
        return isMarcada() ? "F" : "#";
    }
}