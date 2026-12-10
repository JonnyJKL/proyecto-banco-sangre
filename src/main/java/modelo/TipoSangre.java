package modelo;

public enum TipoSangre {

    // Lista de los 8 tipos de sangre que existen
    A_POSITIVO("A+"),
    A_NEGATIVO("A-"),
    B_POSITIVO("B+"),
    B_NEGATIVO("B-"),
    AB_POSITIVO("AB+"),
    AB_NEGATIVO("AB-"),
    O_POSITIVO("O+"),
    O_NEGATIVO("O-");

    private final String tipoSangre;

    // Constructor del enum
    private TipoSangre(String tipoSangre){
        this.tipoSangre = tipoSangre;
    }

    // Metodo get
    public String getTipoSangre(){
        return tipoSangre;
    }
}