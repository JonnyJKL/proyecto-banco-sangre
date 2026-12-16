import excepciones.DonanteNoAptoException;
import modelo.Donante;
import modelo.PersonalMedico;
import modelo.TipoSangre;
import persistencia.GestorBanco;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Objects;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        // Main Final con pruebas formales pendientes
        Scanner teclado = new Scanner(System.in);
        String opcion;
        boolean bandera = true;
        GestorBanco gestorBanco = new GestorBanco("inventario.txt","historial_donaciones.txt");

        while (bandera){

            System.out.println();
            System.out.println("*** BIENVENIDO AL BANCO DE SANGRE VitalFlow ***");
            cargarDatosIniciales(gestorBanco);
            mostrarMenu();
            System.out.println();
            System.out.print("Elija una opcion: ");
            opcion = teclado.nextLine();

            switch (opcion){
                case "1" -> gestorBanco.mostrarInventario();
                case "2" -> ingresarDatos(gestorBanco);
                case "4" -> mostrarListaDonantes(gestorBanco);
                case "5" -> mostrarListaMedicos(gestorBanco);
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
        System.out.println("4. Ver lista de donantes");
        System.out.println("5. Ver lista de personal medico");
        System.out.println("6. Ver historial de donaciones");
        System.out.println("0. Guardar y salir");
    }

    public static void cargarDatosIniciales(GestorBanco gestorBanco){

        // Carga el inventario del archivo txt
        gestorBanco.cargarInventario();

        // Personal medico predefinido al iniciar el programa
        gestorBanco.agregarPersonalMedico(new PersonalMedico("PM-1", "Alonso Hernandez", TipoSangre.B_POSITIVO.getTipoSangre(), "88673441", "Hematologo"));
        gestorBanco.agregarPersonalMedico(new PersonalMedico("PM-2", "Esteban Macias", TipoSangre.O_POSITIVO.getTipoSangre(), "23283931", "Hematologo"));
        gestorBanco.agregarPersonalMedico(new PersonalMedico("PM-3", "Rodrigo Luna", TipoSangre.O_NEGATIVO.getTipoSangre(), "47193726", "Hematologo"));
    }

    public static void ingresarDatos(GestorBanco gestorBanco){

        System.out.println();
        System.out.println("*REGISTRO DE UN DONANTE*");
        System.out.println("AVISO: Por defecto cada donante puede donar 450ml equivalente a una bolsa de sangre.");

        Scanner teclado = new Scanner(System.in);
        String id;
        String nombre;
        LocalDate ultimaDonacion = null;
        double hemoglobina;
        String tipoSangreIntroducida;

        System.out.print("Ingrese el id (Ejemplo D-1): ");
        id = teclado.nextLine();
        System.out.print("Ingrese el nombre: ");
        nombre = teclado.nextLine();
        // Evaluo si el tipo de snagreg existe
        tipoSangreIntroducida=validarTipoSangreIntroducida(teclado);
        System.out.println();

        // Si la fecha introducida no es valida no se rompe
        /*System.out.print("Es su primera donacion? S/N: ");
        String primeraDonacion = teclado.nextLine();*/
        boolean bandera;
        do {
            bandera = true;
            try {
                System.out.println("AVISO: Si usted nunca a donado ingrese N");
                System.out.print("Ingrese la fecha de ultima donacion (AAAA-MM-DD): ");
                String fechaUltimaDonacion = teclado.nextLine();

                if (fechaUltimaDonacion.equals("N")){
                    ultimaDonacion = LocalDate.now();
                    //System.out.println("-Fecha configurada al dia de hoy");
                }else{
                    ultimaDonacion = LocalDate.parse(fechaUltimaDonacion);
                }

            }catch (DateTimeParseException e){
                System.out.println("-Fecha introducida no valida, intente nuevamente");
                bandera = false;
            }
        }while (!bandera);



        System.out.print("Ingrese la hemoglobina: ");
        hemoglobina = Double.parseDouble(teclado.nextLine());

        System.out.print("Ingrese el id de medico responsable (Ejemplo PM-1): ");
        String medicoR = teclado.nextLine();

        Donante donanteARegistrar = new Donante(id,nombre,tipoSangreIntroducida,ultimaDonacion,hemoglobina);

        // Intento hacer el registro y si falla se recupera
        try {
            donanteARegistrar.registrarDonacion(gestorBanco.ESTANDAR_DE_ML_POR_BOLSA);
        }catch(DonanteNoAptoException e){
            System.out.println(e.getMessage());
        }

        //gestorBanco.agregarDonante(new Donante(id,nombre,tipoSangreIntroducida,ultimaDonacion,hemoglobina));
        // Prueba de guardado
        //gestorBanco.guardarAnexoHistorialDonacion(LocalDate.now(),id,tipoSangreIntroducida, gestorBanco.ESTANDAR_DE_ML_POR_BOLSA, medicoR);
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

    public static void mostrarListaMedicos(GestorBanco gb){

        for (PersonalMedico pm : gb.getPersonalMedico()){
            System.out.println(pm);
        }
    }
}