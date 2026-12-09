import java.io.Serializable;

class Parcela implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int numero;
    private Cultivo cultivo;
    private Animal animal;
    private boolean arada;

    public Parcela(int numero) {
        this.numero = numero;
        this.cultivo = null;
        this.animal = null;
        this.arada = false;
    }
    public void arar() {
        arada = true;
    }

    public boolean estaArada() {
        return arada;
    }
    public void plantar(Cultivo cultivo) {

        if (this.cultivo == null && arada) {
            this.cultivo = cultivo;
        }
    }

    public void colocarAnimal(Animal animal) {

        if (this.animal == null) {
            this.animal = animal;
        }
    }

    public void cosechar() {
        cultivo = null;
        arada = false;
    }

    public void avanzarDia(int diaActual) {

        if (cultivo != null) {
            cultivo.avanzarDia(diaActual);
        }

        if (animal != null) {
            animal.avanzarDia(diaActual);
        }
    }

    public int getNumero() {
        return numero;
    }

    public Cultivo getCultivo() {
        return cultivo;
    }

    public Animal getAnimal() {
        return animal;
    }
}