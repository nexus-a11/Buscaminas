package persistencia;

import java.io.IOException;
import modelo.Tablero;

//Para guardar y cargar el estado del juego
public interface Persistible {
    void guardar(Tablero tablero) throws IOException;
    Tablero cargar() throws IOException, ClassNotFoundException;
    boolean existePartida();
}