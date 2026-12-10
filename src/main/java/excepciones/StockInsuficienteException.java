package excepciones;

public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException(String message) {
        super(message);
    }

    //Se lanza si se solicita un volumen de sangre que no
    //está disponible en el inventario.
}
