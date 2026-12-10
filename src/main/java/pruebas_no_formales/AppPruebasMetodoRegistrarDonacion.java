package pruebas_no_formales;

import excepciones.DonanteNoAptoException;
import modelo.Donante;

import java.time.LocalDate;

public class AppPruebasMetodoRegistrarDonacion {
    public static void main(String[] args) {

        LocalDate fecha = LocalDate.now();
        LocalDate fecha2 = LocalDate.of(2026,11,12); // int año, int mes, int dia, pongo una fecha personalizada para probar
        Donante don2 = new Donante("45","Raul", "A+", fecha2, 15.5);

        // LA CAPTURA DE LA EXCEPCION FUNCIONA AL INTENTAR REGISTRAR UN DONANTE
        try {

            don2.registrarDonacion(50);

        }catch (DonanteNoAptoException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}