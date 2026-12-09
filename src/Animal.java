import java.io.Serializable;

abstract class Animal implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final int precioCompra;
    private final int costoAlimento;
    private final int diasParaProducir;

    private int progresoProduccion;
    private int ultimoDiaComio;
    private boolean productoListo;

    public Animal(
            String nombre,
            int precioCompra,
            int costoAlimento,
            int diasParaProducir
    ) {
        this.nombre = nombre;
        this.precioCompra = precioCompra;
        this.costoAlimento = costoAlimento;
        this.diasParaProducir = diasParaProducir;
        this.progresoProduccion = 0;
        this.ultimoDiaComio = -1;
        this.productoListo = false;
    }

    public boolean puedeComer(int diaActual) {
        return ultimoDiaComio != diaActual;
    }

    public void comer(int diaActual) {
        ultimoDiaComio = diaActual;
    }

    public void avanzarDia(int diaActual) {

        if (!(this instanceof Producible)) {
            return;
        }

        boolean comioElDiaAnterior =
                ultimoDiaComio == diaActual - 1;

        if (comioElDiaAnterior && !productoListo) {

            progresoProduccion++;

            if (progresoProduccion >= diasParaProducir) {
                productoListo = true;
            }
        }
    }

    public Producto recolectarProducto() {

        if (!(this instanceof Producible)) {
            return null;
        }

        if (!productoListo) {
            return null;
        }

        Producto producto = ((Producible) this).producir();

        productoListo = false;
        progresoProduccion = 0;

        return producto;
    }

    public String getDescripcion(int diaActual) {

        String alimentacion;

        if (ultimoDiaComio == diaActual) {
            alimentacion = "alimentado hoy";
        } else {
            alimentacion = "no alimentado hoy";
        }

        String produccion;

        if (productoListo) {
            produccion = "producto listo";
        } else {
            produccion = "producción "
                    + progresoProduccion
                    + "/"
                    + diasParaProducir;
        }

        return nombre
                + " - "
                + alimentacion
                + " - "
                + produccion;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecioCompra() {
        return precioCompra;
    }

    public int getCostoAlimento() {
        return costoAlimento;
    }

    public boolean isProductoListo() {
        return productoListo;
    }
}


class Vaca extends Animal implements Producible {


    public Vaca() {
        super("vaca", 50, 5, 2);
    }

    @Override
    public Producto producir() {
        return new Leche(1);
    }
    }


class Gallina extends Animal implements Producible{

    public Gallina() {
        super("gallina", 25, 2, 1);
    }

    @Override
    public Producto producir() {
        return new Huevo(1);
    }
}


class Oveja extends Animal implements Producible{

    public Oveja() {
        super("oveja", 40, 4, 3);
    }

    @Override
    public Producto producir() {
        return new Lana(1);
    }
}


class Abeja extends Animal implements Producible{

    public Abeja() {
        super("abeja", 30, 1, 2);
    }

    @Override
    public Producto producir() {
        return new Miel(1);
    }
}

