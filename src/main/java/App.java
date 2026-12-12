import modelo.Donante;
import modelo.TipoSangre;
import persistencia.GestorBanco;
import java.time.LocalDate;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        // Main Final con pruebas formales pendientes
        Scanner teclado = new Scanner(System.in);
        String opcion;
        boolean bandera = true;
        GestorBanco gestorBanco = new GestorBanco("inventario.txt","historial_donaciones.txt");
        // Prueba con objeto donante
        //Donante don1 = new Donante("01","Armando", TipoSangre.AB_POSITIVO.getTipoSangre(), LocalDate.now(), 13.5);
        //System.out.println();
        //System.out.println(don1);

        while (bandera){

            System.out.println("*** BIENVENIDO AL BANCO DE SANGRE VitalFlow ***");
            gestorBanco.cargarInventario();
            mostrarMenu();
            System.out.println();
            System.out.println("Elija una opcion: ");
            opcion = teclado.nextLine();

            switch (opcion){
                case "1" -> gestorBanco.mostrarInventario();
                case "2" -> {
                    System.out.println("*REGISTRO DE UN DONANTE*");
                    ingresarDatos(gestorBanco);
                    //gestorBanco.guardarDonante(don1);
                } // llamar al gestor
                case "4" -> mostrarListaDonantes(gestorBanco);
                case "0" -> {
                    System.out.println("*Has salido del programa.*");
                    gestorBanco.guardarHistorialDonacion();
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
        System.out.println("4. Lista de donantes y personal medico");
        System.out.println("0. Guardar y salir");
    }

    public static void ingresarDatos(GestorBanco gestorBanco){

        Scanner teclado = new Scanner(System.in);
        //GestorBanco gb = new GestorBanco("inventario.txt","historial_donaciones.txt");
        //Donante donante;
        String id;
        String nombre;
        LocalDate ultimaDonacion;
        double hemoglobina;
        String tipoSangreIntroducida;

        System.out.print("Ingrese el id: ");
        id = teclado.nextLine();
        System.out.print("Ingrese el nombre: ");
        nombre = teclado.nextLine();
        // Si el tipo de sangre es correcto entonces continuamos
        tipoSangreIntroducida=validarTipoSangreIntroducida(teclado);
        System.out.println();
        System.out.print("Ingrese la fecha de ultima donacion (AAAA-MM-DD): ");
        ultimaDonacion = LocalDate.parse(teclado.nextLine());

        System.out.print("Ingrese la hemoglobina: ");
        hemoglobina = Double.parseDouble(teclado.nextLine());

        gestorBanco.agregarDonante(new Donante(id,nombre,tipoSangreIntroducida,ultimaDonacion,hemoglobina));

        // Prueba temporal para ver si se visualiza el donante que recien se agrego
        for (Donante donante : gestorBanco.getDonantes()){
            System.out.println(donante);
        }
    }

    public static String validarTipoSangreIntroducida (Scanner teclado){
        boolean bandera = false;
        String tipoSangreIntroducida;

        do {
            System.out.print("Ingresa tu tipo de sangre (A+,A-): ");
            tipoSangreIntroducida = teclado.nextLine();

            for (TipoSangre t : TipoSangre.values()){
                if (t.getTipoSangre().equals(tipoSangreIntroducida)){
                    System.out.println("-El tipo de sangre es valido");
                    bandera=true;
                }
            }
        }while (!bandera);

        return tipoSangreIntroducida;
    }

    public static void mostrarListaDonantes (GestorBanco gb){

        for (Donante donante : gb.getDonantes()){
            System.out.println(donante);
        }
    }
}