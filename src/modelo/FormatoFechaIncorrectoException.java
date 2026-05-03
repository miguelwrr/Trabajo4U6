package modelo;

/**
 * Excepción personalizada para indicar errores en el formato de fecha.
 */
public class FormatoFechaIncorrectoException extends Exception {
    public FormatoFechaIncorrectoException(String mensaje) {
        super(mensaje);
    }
}
