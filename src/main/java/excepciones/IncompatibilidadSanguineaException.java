package excepciones;

public class IncompatibilidadSanguineaException extends RuntimeException {
    public IncompatibilidadSanguineaException(String message) {
        super(message);
    }

    //Se lanza si se intenta asignar o transfundir
    //una bolsa de sangre a un paciente/receptor cuyo tipo de sangre no es compatible
    //(según la tabla universal de compatibilidad).
}
