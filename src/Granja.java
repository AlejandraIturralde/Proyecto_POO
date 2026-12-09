import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

class Granja implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<Parcela> parcelas;

    public Granja() {
        parcelas = new ArrayList<>();
    }

    public void agregarParcela(Parcela parcela) {
        parcelas.add(parcela);
    }

    public Parcela buscarParcelaSinCultivo() {

        for (Parcela parcela : parcelas) {
            if (parcela.getCultivo() == null) {
                return parcela;
            }
        }

        return null;
    }

    public Parcela buscarParcelaSinAnimal() {

        for (Parcela parcela : parcelas) {
            if (parcela.getAnimal() == null) {
                return parcela;
            }
        }

        return null;
    }

    public List<Animal> getAnimales() {

        List<Animal> animales = new ArrayList<>();

        for (Parcela parcela : parcelas) {
            if (parcela.getAnimal() != null) {
                animales.add(parcela.getAnimal());
            }
        }

        return animales;
    }

    public void avanzarDia(int diaActual) {

        for (Parcela parcela : parcelas) {
            parcela.avanzarDia(diaActual);
        }
    }

    public int getCantidadParcelas() {
        return parcelas.size();
    }

    public List<Parcela> getParcelas() {
        return parcelas;
    }
    public Parcela buscarParcelaSinArar() {

        for (Parcela parcela : parcelas) {
            if (!parcela.estaArada()) {
                return parcela;
            }
        }

        return null;
    }

    public Parcela buscarParcelaAradaSinCultivo() {

        for (Parcela parcela : parcelas) {
            if (parcela.estaArada() && parcela.getCultivo() == null) {
                return parcela;
            }
        }

        return null;
    }

    public boolean tieneParcelaSinArar() {

        for (Parcela parcela : parcelas) {
            if (!parcela.estaArada()) {
                return true;
            }
        }

        return false;
    }

    public boolean tieneParcelaAradaSinCultivo() {

        for (Parcela parcela : parcelas) {
            if (parcela.estaArada() && parcela.getCultivo() == null) {
                return true;
            }
        }

        return false;
    }
    public boolean tieneCultivosParaRegar(int diaActual) {

        for (Parcela parcela : parcelas) {

            Cultivo cultivo = parcela.getCultivo();

            if (cultivo != null && cultivo.puedeRegarse(diaActual)) {
                return true;
            }
        }

        return false;
    }
}