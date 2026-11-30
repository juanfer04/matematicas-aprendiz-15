package co.sena.adso.sucesiones.exception;

public class FueraDeRangoException extends RuntimeException {

    public FueraDeRangoException(String mensaje) {
        super(mensaje);
    }
}