import excepciones.DonanteNoAptoException;
import modelo.Donante;
import modelo.PersonalMedico;
import modelo.TipoSangre;
import persistencia.GestorBanco;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class App { // Probando
    public static void main(String[] args) {

        // Main Final con pruebas formales pendientes
        Scanner teclado = new Scanner(System.in);
        GestorBanco gestorBanco = new GestorBanco("inventario.txt","historial_donaciones.txt");
        String opcion;
        boolean bandera = true;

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
                case "2" -> {
                    //ingresarDatos(gestorBanco);
                    registrarDonacion(gestorBanco, teclado);
                }
                case "3" -> System.out.println("Pendiente asignar bolsas a receptor");
                case "4" -> mostrarListaDonantes(gestorBanco);
                case "5" -> mostrarListaMedicos(gestorBanco);
                case "6" -> System.out.println("Pendiente mostrar historial de donaciones");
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
        System.out.println("4. Mostrar lista de donantes");
        System.out.println("5. Mostrar lista de personal medico");
        System.out.println("6. Mostrar historial de donaciones");
        System.out.println("0. Guardar y salir");
    }

    public static void cargarDatosIniciales(GestorBanco gestorBanco){

        // Carga el inventario del archivo txt
        gestorBanco.cargarInventario();

        // Donantes validos predefinidos al iniciar el programa
        gestorBanco.agregarDonante(new Donante("D-1","Alan Macias",TipoSangre.B_POSITIVO.getTipoSangre(), LocalDate.parse("2025-12-03"),13.7));
        gestorBanco.agregarDonante(new Donante("D-2","Ramiro Perez",TipoSangre.O_POSITIVO.getTipoSangre(), LocalDate.parse("2024-05-23"),14.1));
        gestorBanco.agregarDonante(new Donante("D-3","Lucia Gomez",TipoSangre.O_NEGATIVO.getTipoSangre(), LocalDate.parse("2026-01-10"),12.8));

        // Personal medico predefinido al iniciar el programa
        gestorBanco.agregarPersonalMedico(new PersonalMedico("PM-1", "Alonso Hernandez", TipoSangre.B_POSITIVO.getTipoSangre(), "88673441", "Hematologo"));
        gestorBanco.agregarPersonalMedico(new PersonalMedico("PM-2", "Esteban Macias", TipoSangre.O_POSITIVO.getTipoSangre(), "23283931", "Hematologo"));
        gestorBanco.agregarPersonalMedico(new PersonalMedico("PM-3", "Rodrigo Luna", TipoSangre.O_NEGATIVO.getTipoSangre(), "47193726", "Hematologo"));
    }

    public static void registrarDonacion(GestorBanco gestorBanco, Scanner teclado){

        String opcion;

        System.out.println("\n*** Bienvenido al registro ***");
        System.out.println("1. Registrar CON id previo");
        System.out.println("2. Registrar SIN id previo");
        System.out.println("Elija una opcion: ");
        opcion = teclado.nextLine();

        switch (opcion){
            case "1" -> {
                String idIngresado;
                System.out.println("Ingrese el id: ");
                idIngresado = teclado.nextLine();

                // getDonantes retorna la lista a iterar
                for (Donante donanteAbuscar : gestorBanco.getDonantes()){

                    if (idIngresado.equals(donanteAbuscar.getId())){
                        System.out.println(donanteAbuscar);
                        donanteAbuscar.registrarDonacion(gestorBanco.ESTANDAR_DE_ML_POR_BOLSA);
                    }
                }
                //System.out.println(.contains());
            }
            case "2" -> ingresarDatos(gestorBanco);
            default -> System.out.println("Opcion no valida...");
        }

    }

    public static void ingresarDatos(GestorBanco gestorBanco){

        System.out.println();
        System.out.println("*REGISTRO DE UN DONANTE*");
        System.out.println("AVISO: Por defecto cada donante puede donar 450ml (equivalente a una bolsa de sangre).");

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

        // Si la fecha introducida no es valida no se rompe y continua hasta que lo sea
        boolean bandera;
        do {
            bandera = true;
            try {
                System.out.println("AVISO: Si usted nunca a donado ingrese N");
                System.out.print("Ingrese la fecha de ultima donacion (AAAA-MM-DD): ");
                String fechaUltimaDonacion = teclado.nextLine();

                if (fechaUltimaDonacion.equals("N")){
                    ultimaDonacion = LocalDate.now(); // Tomo la fecha actual anteriormente no ha donado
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

            for (TipoSangre tipo : TipoSangre.values()){
                if (tipo.getTipoSangre().equals(tipoSangreIntroducida)){
                    System.out.println("-Su tipo de sangre es valido");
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