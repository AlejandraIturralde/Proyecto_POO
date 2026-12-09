class ArchivoJuegoException extends Exception {

    public ArchivoJuegoException(String mensaje) {
        super(mensaje);
    }

    public ArchivoJuegoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}