import java.io.*;
import java.util.ArrayList;

public class GestorPersistencia {

    private static final String ARCHIVO_PARTIDAS = "partidas.dat";

    public ArrayList<PartidaJugador> cargarPartidas() throws ArchivoJuegoException {
        File archivo = new File(ARCHIVO_PARTIDAS);

        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        if (archivo.length() == 0) {
            return new ArrayList<>();
        }

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) {

            Object objeto = entrada.readObject();

            return (ArrayList<PartidaJugador>) objeto;

        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            throw new ArchivoJuegoException("No se pudo cargar el archivo de partidas.", e);
        }
    }

    public void guardarPartidas(ArrayList<PartidaJugador> partidas) throws ArchivoJuegoException {
        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(ARCHIVO_PARTIDAS))) {

            salida.writeObject(partidas);

        } catch (IOException e) {
            throw new ArchivoJuegoException("No se pudo guardar el archivo de partidas.", e);
        }
    }

    public PartidaJugador buscarPartida(ArrayList<PartidaJugador> partidas, String nombreJugador) {
        for (PartidaJugador partida : partidas) {
            if (partida.getNombreJugador().equalsIgnoreCase(nombreJugador)) {
                return partida;
            }
        }

        return null;
    }

    public PartidaJugador crearPartidaNueva(String nombreJugador) {
        Granja granja = new Granja();
        Granjero granjero = new Granjero(nombreJugador, granja);
        AvanceTiempo avanceTiempo = new AvanceTiempo();
        PartidaJugador partida = new PartidaJugador(granjero, avanceTiempo);
        partida.agregarMovimiento("Se creó una nueva partida para " + nombreJugador);

        return partida;
    }
}