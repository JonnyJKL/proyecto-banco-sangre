package modelo;

import excepciones.DonanteNoAptoException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Donante extends Persona implements Donable {

    private LocalDate ultimaDonacion;
    private double hemoglobina;

    public Donante(String id, String nombre, String tipoSangre, LocalDate ultimaDonacion, double hemoglobina) {
        super(id, nombre, tipoSangre);
        this.ultimaDonacion = ultimaDonacion;
        this.hemoglobina = hemoglobina;
    }

    public LocalDate getUltimaDonacion() {
        return ultimaDonacion;
    }

    public void setUltimaDonacion(LocalDate ultimaDonacion) {
        this.ultimaDonacion = ultimaDonacion;
    }

    public double getHemoglobina() {
        return hemoglobina;
    }

    public void setHemoglobina(double hemoglobina) {
        this.hemoglobina = hemoglobina;
    }

    @Override
    public void registrarDonacion(double volumenML) {

        // DE MOMENTO ESTA TERMINADO ESTE METODO, TENGO PENDIENTE OPTIMIZAR SI ES NECESARIO

        String causa;
        if (volumenML<= 0){
            System.out.println("El volumen de la donacion debe ser mayor que 0 mL");
        }

        if (!esAptoParaDonar()){

            if (hemoglobina < 12.5 || hemoglobina > 18.5){
                causa = "su hemoglobina es: " + hemoglobina + "g/dL " + "y esta fuera de rango requerido (12.5 g/dL a 18.5 g/dL)";
            }else{
                long diasTranscurridos = ChronoUnit.DAYS.between(ultimaDonacion, LocalDate.now());
                causa = "Han pasado: " + diasTranscurridos + " dias desde la ultima donacion (se requieren mas de 90 dias)";
            }

            throw new DonanteNoAptoException("-Donante: " + getNombre() + " con id (" + getId() + ") NO ES APTO PARA DONAR " + causa);
        }

        this.ultimaDonacion = LocalDate.now();
    }

    // DE MOMENTO ESTA TERMINADO ESTE METODO, TENGO PENDIENTE OPTIMIZAR SI ES NECESARIO
    @Override
    public boolean esAptoParaDonar() {

        int diasEspera = 90;

        if (ultimaDonacion == null){
            return true;
        }

        long diasTranscurridos = ChronoUnit.DAYS.between(ultimaDonacion, LocalDate.now());
        System.out.println();
        System.out.println("-Dias transcurridos desde la ultima donacion: " + diasTranscurridos);

        // Si su hemoglobina está entre 12.5 y 18.5 g/dL es apto
        // Si su su última donación fue hace más de 90 días es apto
        if (hemoglobina >= 12.5 && hemoglobina <= 18.5 && diasTranscurridos > diasEspera){
            System.out.println();
            System.out.println("-Su hemoglobina esta dentro del rango permitido, ES APTO PARA DONAR");
            System.out.println("-El intervalo de dias de espera es mayor a 90 dias, ES APTO PARA DONAR");
            System.out.println();
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "\nDonante{" + super.toString() +
                "\n\tfecha de ultima Donacion = " + ultimaDonacion +
                ",\n\themoglobina = " + hemoglobina + " g/dL" +
                '}';
    }
}