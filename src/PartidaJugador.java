import java.io.Serializable;
import java.util.ArrayList;

public class PartidaJugador implements Serializable {
    private static final long serialVersionUID = 1L;

    private Granjero granjero;
    private AvanceTiempo avanceTiempo;
    private ArrayList<String> historialMovimientos;

    public PartidaJugador(Granjero granjero, AvanceTiempo avanceTiempo) {
        this.granjero = granjero;
        this.avanceTiempo = avanceTiempo;
        this.historialMovimientos = new ArrayList<>();
    }

    public Granjero getGranjero() {
        return granjero;
    }

    public AvanceTiempo getAvanceTiempo() {
        return avanceTiempo;
    }

    public ArrayList<String> getHistorialMovimientos() {
        return historialMovimientos;
    }

    public void agregarMovimiento(String movimiento) {
        historialMovimientos.add(movimiento);
    }

    public String getNombreJugador() {
        return granjero.getNombre();
    }
}