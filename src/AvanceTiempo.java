import java.io.Serializable;

class AvanceTiempo implements Serializable {
    private static final long serialVersionUID = 1L;

    private int diaActual;

    public AvanceTiempo() {
        diaActual = 1;
    }

    public String dormirUnDia(Granja granja) {

        diaActual++;
        granja.avanzarDia(diaActual);

        return "Has dormido un día.\n"
                + "Ahora estás en el día "
                + diaActual
                + ".";
    }

    public String avanzarTiempo(
            Granja granja,
            Granjero granjero,
            int dias
    ) {

        StringBuilder mensaje = new StringBuilder();

        mensaje.append("Avance automático de ")
                .append(dias)
                .append(" días:\n\n");

        for (int i = 0; i < dias; i++) {

            mensaje.append("Día ")
                    .append(diaActual)
                    .append(":\n");

            String alimentacion =
                    granjero.alimentarTodosAnimales(diaActual);
            String riego =
                    granjero.regarCultivos(diaActual);

            if (!riego.equals("No tienes cultivos disponibles para regar.")) {
                mensaje.append(riego)
                        .append("\n");
            }

            if (!alimentacion.equals(
                    "No tienes animales para alimentar."
            )) {
                mensaje.append(alimentacion)
                        .append("\n");
            }

            diaActual++;
            granja.avanzarDia(diaActual);

            String recoleccion =
                    granjero.recolectarYVenderAutomatico();

            if (!recoleccion.isEmpty()) {
                mensaje.append(recoleccion)
                        .append("\n");
            }

            mensaje.append("\n");
        }

        mensaje.append("Día actual: ")
                .append(diaActual)
                .append(".\n");

        mensaje.append("Monedas actuales: ")
                .append(granjero.getMonedas())
                .append(".");

        return mensaje.toString().trim();
    }

    public int getDiaActual() {
        return diaActual;
    }
}