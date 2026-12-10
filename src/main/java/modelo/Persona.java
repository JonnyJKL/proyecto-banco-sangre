package modelo;

public abstract class Persona {

    // Clase abstracta modelo.Persona
    private String id;
    private String nombre;
    private String tipoSangre;

    public Persona(String id, String nombre, String tipoSangre) {
        this.id = id;
        this.nombre = nombre;
        this.tipoSangre = tipoSangre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(String tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    @Override
    public String toString() {
        return "modelo.Persona{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", tipoSangre='" + tipoSangre + '\'' +
                '}';
    }
}