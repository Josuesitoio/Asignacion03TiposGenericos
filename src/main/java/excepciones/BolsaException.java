package excepciones;
/**
 * para marcar los errores usaremos excepciones
 */
public class BolsaException extends RuntimeException {
    /**
     * El constructor vacio que se pidio
     */
    public BolsaException() {
        super();
    }
    /**
     * Recibimos un mensaje con el constructor
     * @param e mensaje marcara error
     */
    public BolsaException(String e) {
        super(e);
    }
}
