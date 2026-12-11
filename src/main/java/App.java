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
        GestorBanco gestorBanco = new GestorBanco();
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
                    System.out.println("*REGISTRO DEL DONANTE*");
                    ingresarDatos();
                    //gestorBanco.guardarDonante(don1);
                } // llamar al gestor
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
        System.out.println("5. Lista de donantes y personal medico");
        System.out.println("0. Guardar y salir");
    }

    public static void ingresarDatos(){

        Scanner teclado = new Scanner(System.in);

        String id;
        String nombre;
        String tipoSangre;
        String ultimaDonacion;
        double hemoglobina;

        TipoSangre tipos;
        
        String tipoSangreIntroducida;

        //String comp = new String(tipoSangreIntroducida);

        System.out.print("Ingrese el id: ");
        id = teclado.nextLine();
        System.out.print("Ingrese el nombre: ");
        nombre = teclado.nextLine();
        /*System.out.println("Ingrese el tipo de sangre: ");
        tipoSangreIntroducida = teclado.nextLine();*/

        //TipoSangre resultado = TipoSangre.valueOf(tipoSangreIntroducida);

        //System.out.println(resultado.getTipoSangre());

        validarTipoSangreIntroducida(teclado);
        System.out.println();


        // Si el tipo de sangre coincide entonces se guarda en tipos
        //tipos = TipoSangre.valueOf(tipoSangreIntroducida);


        System.out.println("Ingrese la fecha de ultima donacion: ");
        ultimaDonacion = teclado.nextLine();
        System.out.println("Ingrese la hemoglobina: ");
        hemoglobina = Double.parseDouble(teclado.nextLine());
    }

    public static void validarTipoSangreIntroducida (Scanner teclado){
        boolean bandera = false;
        String tipoSangreIntroducida;
        
        while (!bandera){

            System.out.println("Ingresa tu tipo de sangre: ");
            tipoSangreIntroducida=teclado.nextLine();

            for (TipoSangre t : TipoSangre.values()){
                if (t.getTipoSangre().equals(tipoSangreIntroducida)){
                    System.out.println("** TIPO DE SANGRE VALIDO**");
                    bandera=true;
                }
            }
        }
    }
}