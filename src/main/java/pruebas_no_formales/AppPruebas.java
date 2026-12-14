package pruebas_no_formales;

import modelo.Donante;
import modelo.TipoSangre;
import persistencia.GestorBanco;

import java.time.LocalDate;
import java.util.Scanner;

public class AppPruebas {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        String opcion;
        boolean bandera = true;
        GestorBanco gestorBanco = new GestorBanco("inventario.txt","historial_donaciones.txt");
        Donante don1 = new Donante("01","Armando", TipoSangre.AB_POSITIVO.getTipoSangre(), LocalDate.now(), 34.5);

        System.out.println();
        System.out.println(don1);

        while (bandera){

            System.out.println("*** BIENVENIDO AL BANCO DE SANGRE VitalFlow ***");
            gestorBanco.cargarInventario();
            mostrarMenu();
            System.out.println();
            System.out.println("Elija una opcion: ");
            opcion = teclado.nextLine();

            switch (opcion){
                case "1" -> {
                    gestorBanco.inicializarInventarioVacio();
                    gestorBanco.mostrarInventario();
                }
                case "2" -> {
                    gestorBanco.agregarDonante(don1);

                } // llamar al gestor
                case "0" -> {
                    System.out.println("*Has salido del programa.*");
                    //gestorBanco.guardarHistorialDonacion();
                    bandera = false;
                }
                default -> System.out.println("Opcion no valida, intente nuevamente");
            }
        }
    }

    private static void mostrarMenu(){

        System.out.println();
        System.out.println("1. Mostrar inventario actual de bolsas de sangre");
        System.out.println("2. Registrar donacion");
        System.out.println("3. Asignar bolsas a receptor (Validando compatibilidad y stock)");
        System.out.println("5. Lista de donantes y personal medico");
        System.out.println("0. Guardar y salir");
    }


}