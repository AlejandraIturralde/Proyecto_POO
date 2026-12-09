import java.io.Serializable;

abstract class Cultivo implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final int precioSemilla;
    private final int gananciaCosecha;
    private final int diasCrecimiento;
    private int diasCrecidos;
    private int ultimoDiaRegado;

    public Cultivo(
            String nombre,
            int precioSemilla,
            int gananciaCosecha,
            int diasCrecimiento
    ) {
        this.nombre = nombre;
        this.precioSemilla = precioSemilla;
        this.gananciaCosecha = gananciaCosecha;
        this.diasCrecimiento = diasCrecimiento;
        this.diasCrecidos = 0;
        this.ultimoDiaRegado = -1;
    }

    public boolean puedeRegarse(int diaActual) {
        return !estaListo() && ultimoDiaRegado != diaActual;
    }

    public void regar(int diaActual) {
        if (puedeRegarse(diaActual)) {
            ultimoDiaRegado = diaActual;
        }
    }

    public void avanzarDia(int diaActual) {
        boolean fueRegadoAyer = ultimoDiaRegado == diaActual - 1;

        if (!estaListo() && fueRegadoAyer) {
            diasCrecidos++;
        }
    }

    public boolean estaListo() {
        return diasCrecidos >= diasCrecimiento;
    }

    public String getDescripcion(int diaActual) {

        String riego;

        if (estaListo()) {
            riego = "ya no necesita riego";
        } else if (ultimoDiaRegado == diaActual) {
            riego = "regado hoy";
        } else {
            riego = "no regado hoy";
        }

        if (estaListo()) {
            return nombre + " listo para cosechar - " + riego;
        }

        return nombre
                + " - crecimiento: "
                + diasCrecidos
                + "/"
                + diasCrecimiento
                + " días - "
                + riego;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecioSemilla() {
        return precioSemilla;
    }

    public int getGananciaCosecha() {
        return gananciaCosecha;
    }
}

class Papa extends Cultivo {

    public Papa() {
        super("papa", 10, 30, 2);
    }
}

class Zanahoria extends Cultivo {

    public Zanahoria() {
        super("zanahoria", 8, 24, 2);
    }
}

class Trigo extends Cultivo {

    public Trigo() {
        super("trigo", 12, 36, 3);
    }
}

class Maiz extends Cultivo {

    public Maiz() {
        super("maíz", 15, 50, 4);
    }
}