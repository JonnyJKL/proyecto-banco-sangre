package excepciones;

public class DonanteNoAptoException extends RuntimeException {
    public DonanteNoAptoException(String message) {
        super(message);
    }

    // Se lanza si se intenta registrar una donación de un donante
    // que no cumple con los niveles de hemoglobina o el tiempo de espera.
}