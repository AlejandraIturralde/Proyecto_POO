import java.io.Serializable;

abstract class Producto implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final int precioVenta;
    private final int cantidad;

    public Producto(
            String nombre,
            int precioVenta,
            int cantidad
    ) {
        this.nombre = nombre;
        this.precioVenta = precioVenta;
        this.cantidad = cantidad;
    }

    public int getValorTotal() {
        return precioVenta * cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecioVenta() {
        return precioVenta;
    }

    public int getCantidad() {
        return cantidad;
    }
}


class Leche extends Producto {

    public Leche(int cantidad) {
        super("leche", 15, cantidad);
    }
}


class Huevo extends Producto {

    public Huevo(int cantidad) {
        super("huevo", 8, cantidad);
    }
}


class Lana extends Producto {

    public Lana(int cantidad) {
        super("lana", 18, cantidad);
    }
}


class Miel extends Producto {

    public Miel(int cantidad) {
        super("miel", 10, cantidad);
    }
}