import java.io.Serializable;
import java.util.List;

class Granjero implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String nombre;
    private int monedas;
    private final Granja granja;

    private static final int MONEDAS_INICIALES = 100;
    private static final int PRECIO_PARCELA = 20;

    public Granjero(String nombre, Granja granja) {
        this.nombre = nombre;
        this.monedas = MONEDAS_INICIALES;
        this.granja = granja;
    }

    public String comprarParcela() {

        if (monedas < PRECIO_PARCELA) {
            return "No tienes suficientes monedas para comprar una parcela.";
        }

        monedas -= PRECIO_PARCELA;

        Parcela parcela = new Parcela(
                granja.getCantidadParcelas() + 1
        );

        granja.agregarParcela(parcela);

        return "Has comprado una parcela -"
                + PRECIO_PARCELA
                + " monedas.\n"
                + "Parcelas actuales: "
                + granja.getCantidadParcelas()
                + ".";
    }
    public String ararParcela() {

        Parcela parcela = granja.buscarParcelaSinArar();

        if (parcela == null) {
            return "No tienes parcelas disponibles para arar.";
        }

        parcela.arar();

        return "Has arado la parcela "
                + parcela.getNumero()
                + ". Ahora puedes plantar un cultivo.";
    }
    public String comprarSemilla(Cultivo cultivo) {

        Parcela parcela = granja.buscarParcelaAradaSinCultivo();

        if (parcela == null) {
            return "No tienes parcelas aradas disponibles. Primero compra una parcela y luego árala.";
        }

        if (monedas < cultivo.getPrecioSemilla()) {
            return "No tienes suficientes monedas para comprar semillas de "
                    + cultivo.getNombre()
                    + ".";
        }

        monedas -= cultivo.getPrecioSemilla();
        parcela.plantar(cultivo);

        return "Has comprado semillas de "
                + cultivo.getNombre()
                + " y se han plantado en la parcela "
                + parcela.getNumero()
                + " -"
                + cultivo.getPrecioSemilla()
                + " monedas.";
    }

    public String comprarAnimal(Animal animal) {

        Parcela parcela = granja.buscarParcelaSinAnimal();

        if (parcela == null) {
            return "No tienes una parcela disponible para colocar el animal.";
        }

        if (monedas < animal.getPrecioCompra()) {
            return "No tienes suficientes monedas para comprar "
                    + animal.getNombre()
                    + ".";
        }

        monedas -= animal.getPrecioCompra();
        parcela.colocarAnimal(animal);

        return "Se ha comprado "
                + animal.getNombre()
                + " y se ha colocado en la parcela "
                + parcela.getNumero()
                + " -"
                + animal.getPrecioCompra()
                + " monedas.";
    }
    public String regarCultivos(int diaActual) {

        StringBuilder mensaje = new StringBuilder();
        boolean seRegoAlgo = false;

        for (Parcela parcela : granja.getParcelas()) {

            Cultivo cultivo = parcela.getCultivo();

            if (cultivo != null && cultivo.puedeRegarse(diaActual)) {

                cultivo.regar(diaActual);

                mensaje.append("Has regado ")
                        .append(cultivo.getNombre())
                        .append(" en la parcela ")
                        .append(parcela.getNumero())
                        .append(".\n");

                seRegoAlgo = true;
            }
        }

        if (!seRegoAlgo) {
            return "No tienes cultivos disponibles para regar.";
        }

        return mensaje.toString().trim();
    }
    public String alimentarAnimal(Animal animal, int diaActual) {

        if (!animal.puedeComer(diaActual)) {
            return animal.getNombre()
                    + " ya fue alimentado durante el día "
                    + diaActual
                    + ".";
        }

        if (monedas < animal.getCostoAlimento()) {
            return "No tienes suficientes monedas para alimentar a "
                    + animal.getNombre()
                    + ".";
        }

        monedas -= animal.getCostoAlimento();
        animal.comer(diaActual);

        return "Has alimentado a "
                + animal.getNombre()
                + " -"
                + animal.getCostoAlimento()
                + " monedas.";
    }

    public String alimentarTodosAnimales(int diaActual) {

        List<Animal> animales = granja.getAnimales();

        if (animales.isEmpty()) {
            return "No tienes animales para alimentar.";
        }

        StringBuilder mensaje = new StringBuilder();

        for (Animal animal : animales) {

            if (!animal.puedeComer(diaActual)) {
                mensaje.append(animal.getNombre())
                        .append(" ya fue alimentado hoy.\n");

            } else if (monedas >= animal.getCostoAlimento()) {

                monedas -= animal.getCostoAlimento();
                animal.comer(diaActual);

                mensaje.append("Has alimentado a ")
                        .append(animal.getNombre())
                        .append(" -")
                        .append(animal.getCostoAlimento())
                        .append(" monedas.\n");

            } else {
                mensaje.append("No tienes monedas suficientes para alimentar a ")
                        .append(animal.getNombre())
                        .append(".\n");
            }
        }

        return mensaje.toString().trim();
    }

    public String dormir(AvanceTiempo avanceTiempo) {

        return avanceTiempo.dormirUnDia(granja);
    }

    public String avanzarTiempo(
            AvanceTiempo avanceTiempo,
            int dias
    ) {

        return avanceTiempo.avanzarTiempo(
                granja,
                this,
                dias
        );
    }

    public String recolectarYVender() {

        StringBuilder mensaje = new StringBuilder();
        boolean seRecolectoAlgo = false;

        for (Parcela parcela : granja.getParcelas()) {

            Cultivo cultivo = parcela.getCultivo();

            if (cultivo != null && cultivo.estaListo()) {

                int ganancia = cultivo.getGananciaCosecha();
                monedas += ganancia;

                mensaje.append("Se ha cosechado ")
                        .append(cultivo.getNombre())
                        .append(" en la parcela ")
                        .append(parcela.getNumero())
                        .append(" +")
                        .append(ganancia)
                        .append(" monedas.\n");

                parcela.cosechar();
                seRecolectoAlgo = true;
            }

            Animal animal = parcela.getAnimal();

            if (animal != null && animal.isProductoListo()) {

                Producto producto = animal.recolectarProducto();
                int ganancia = producto.getValorTotal();

                monedas += ganancia;

                mensaje.append("Se ha recolectado ")
                        .append(producto.getCantidad())
                        .append(" ")
                        .append(producto.getNombre())
                        .append(" de ")
                        .append(animal.getNombre())
                        .append(" +")
                        .append(ganancia)
                        .append(" monedas.\n");

                seRecolectoAlgo = true;
            }
        }

        if (!seRecolectoAlgo) {
            return "No hay cultivos ni productos listos para recolectar.";
        }

        return mensaje.toString().trim();
    }

    public String recolectarYVenderAutomatico() {

        String resultado = recolectarYVender();

        if (resultado.equals(
                "No hay cultivos ni productos listos para recolectar."
        )) {
            return "";
        }

        return resultado;
    }

    public String consultarEstadoGranja(int diaActual) {

        StringBuilder estado = new StringBuilder();

        estado.append("Jugador: ")
                .append(nombre)
                .append("\n");

        estado.append("Monedas: ")
                .append(monedas)
                .append("\n");

        estado.append("Día actual: ")
                .append(diaActual)
                .append("\n");

        estado.append("Cantidad de parcelas: ")
                .append(granja.getCantidadParcelas())
                .append("\n\n");

        if (granja.getParcelas().isEmpty()) {
            estado.append("No tienes parcelas.");
            return estado.toString();
        }

        for (Parcela parcela : granja.getParcelas()) {

            estado.append("Parcela ")
                    .append(parcela.getNumero())
                    .append(":\n");

            estado.append("Estado del terreno: ")
                    .append(parcela.estaArada() ? "arada" : "sin arar")
                    .append(".\n");

            if (parcela.getCultivo() == null) {
                estado.append("Cultivo: ninguno.\n");
            } else {
                estado.append("Cultivo: ")
                        .append(
                                parcela.getCultivo().getDescripcion(
                                        diaActual
                                )
                        )
                        .append("\n");
            }

            if (parcela.getAnimal() == null) {
                estado.append("Animal: ninguno.\n");
            } else {
                estado.append("Animal: ")
                        .append(
                                parcela.getAnimal().getDescripcion(
                                        diaActual
                                )
                        )
                        .append("\n");
            }

            estado.append("\n");
        }

        return estado.toString().trim();
    }

    public String getNombre() {
        return nombre;
    }

    public int getMonedas() {
        return monedas;
    }

    public Granja getGranja() {
        return granja;
    }

    public void sumarMonedas(int cantidad) {
        monedas += cantidad;
    }
}