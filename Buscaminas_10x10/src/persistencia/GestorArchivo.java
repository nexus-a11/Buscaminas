package persistencia;

import java.io.*;
import modelo.Tablero;

// Guarda y carga el tablero en un archivo binario usando serializacion
public class GestorArchivo implements Persistible {

    private static final String ARCHIVO = "partida.dat";

    @Override
    public void guardar(Tablero tablero) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            out.writeObject(tablero);
        }
    }

    @Override
    public Tablero cargar() throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            return (Tablero) in.readObject();
        }
    }

    @Override
    public boolean existePartida() {
        return new File(ARCHIVO).exists();
    }
}