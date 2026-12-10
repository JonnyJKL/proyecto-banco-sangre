package pruebas_no_formales;

import modelo.Donante;

import java.time.LocalDate;

public class AppPruebasApto {

    //Esta prueba ya funciona, falta implementar la excepcion
    public static void main(String[] args) {

        LocalDate fecha = LocalDate.now();
        LocalDate fecha2 = LocalDate.of(2026,11,12); // int año, int mes, int dia
        Donante don1 = new Donante("45","Raul", "A+", fecha2, 10.5);

        System.out.println("Fecha local ahora: " + fecha);
        System.out.println("Fecha personalizada: " + fecha2);

        if (don1.esAptoParaDonar()){
            System.out.println("SI ES APTO");
        }else{
            System.out.println("NO ES APTO");
        }
    }
}