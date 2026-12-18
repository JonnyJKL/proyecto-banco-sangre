package modelo;

public class PersonalMedico extends Persona {

    String matriculaProfesional;
    String especialidad;

    public PersonalMedico(String id, String nombre, String tipoSangre, String matriculaProfesional, String especialidad) {
        super(id, nombre, tipoSangre);
        this.matriculaProfesional = matriculaProfesional;
        this.especialidad = especialidad;
    }

    public String getMatriculaProfesional() {
        return matriculaProfesional;
    }

    public void setMatriculaProfesional(String matriculaProfesional) {
        this.matriculaProfesional = matriculaProfesional;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "\nPersonalMedico{" + super.toString() +
                "\n\tmatriculaProfesional ='" + matriculaProfesional + '\'' +
                "\n\tespecialidad ='" + especialidad + '\'' +
                '}';
    }
}