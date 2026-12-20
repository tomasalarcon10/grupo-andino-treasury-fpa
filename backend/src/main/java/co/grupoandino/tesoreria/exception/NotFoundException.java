package co.grupoandino.tesoreria.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String entidad, Object id) {
        super(entidad + " " + id);
    }
}
