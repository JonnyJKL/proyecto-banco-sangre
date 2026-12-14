package persistencia;

import modelo.Donante;
import modelo.PersonalMedico;
import modelo.TipoSangre;
import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class GestorBanco {

    // Una bolsa estándar para donación de sangre suele contener 450 ml
    public final double ESTANDAR_DE_ML_POR_BOLSA = 450;

    // Colecciones para administrar donantes, personal medico e inventario.
    private List<Donante> donantes = new ArrayList<>();
    private List<PersonalMedico> personalMedico = new ArrayList<>();
    private Map<String, String> inventarioBolsas = new LinkedHashMap<>(); // use linked para que respetara el orden de las lineas del archivo

    private String rutaInventario;
    private String rutaHistorial;

    public GestorBanco (String rutaInventario, String rutaHistorial){

        this.rutaInventario = rutaInventario;
        this.rutaHistorial = rutaHistorial;
    }

    // Metodo que inicializa el inventario con los tipos de sangre y su disponibilidad en ceros cuando no hay archivo
    public void inicializarInventarioVacio(){

        for (TipoSangre tipos : TipoSangre.values()){
            inventarioBolsas.put(tipos.getTipoSangre(),"0");
        }
    }

    // Metodo que guarda el inventario en el archivo
    public void guardarInventario(){

        try(FileWriter archivo2 = new FileWriter(rutaInventario, true);
            BufferedWriter escritor = new BufferedWriter(archivo2)){

            // Guardo cada tipo de sangre seguido de una coma, despues el valor que le corresponde a la llave en el map
            for (TipoSangre tipos : TipoSangre.values()){
                escritor.write(tipos.getTipoSangre() + "," + inventarioBolsas.get(tipos.getTipoSangre()));
                escritor.newLine();
            }

            System.out.println("-Se guardo la informacion en el inventario con exito.");

        }catch(IOException e){
            System.out.println("ERROR NO SE ESCRIBIO EL INVENTARIO EN EL ARCHIVO");
        }
    }

    // Metodo que carga el archivo con el inventario de bolsas de sangre
    public void cargarInventario(){

        String tipoSangre;
        String cantidadBolsas;

        try(FileReader archivo2 = new FileReader(rutaInventario);
            BufferedReader lector = new BufferedReader(archivo2)){

            String linea;

            while((linea = lector.readLine()) != null ){

                String[] lineaSeparada = linea.split(",");
                tipoSangre = lineaSeparada[0];
                cantidadBolsas = lineaSeparada[1];
                inventarioBolsas.put(tipoSangre,cantidadBolsas);
            }

            System.out.println("\n*Inventario cargado exitosamente*");

        }catch(IOException e){

            System.out.println();
            System.out.println("ERROR AL LEER: " + e.getMessage()); // Muestra a detalle el error si no lee el archivo
            System.out.println();
            System.out.println("-Creando archivo inventario vacio...");
            inicializarInventarioVacio();
            guardarInventario();
            cargarInventario(); // LLamo al mismo metodo para que cargue el archivo recien guardado
        }
    }

    public void mostrarInventario(){
        System.out.println();
        System.out.println("*Lista actual del inventario: ");
        // Uso una expresion lamda para dividir la llave y el valor al imprimir
        inventarioBolsas.forEach((key,value) -> {
            System.out.println("Tipo: " + key + " Bolsas disponibles: " + value);
        });
        System.out.println();
    }

    public void agregarDonante(Donante donante){
        donantes.add(donante);
    }

    public void agregarPersonalMedico(PersonalMedico personalMe){
        personalMedico.add(personalMe);
    }

    public void guardarAnexoHistorialDonacion(LocalDate fecha, String id, String tipo, double volumenML, String medicoResponsable){

        String linea = String.format("%s | %s | %s | %.2f | %s", fecha,id,tipo,volumenML,medicoResponsable);

        try(FileWriter archivo1 = new FileWriter(rutaHistorial, true);
            BufferedWriter escritor = new BufferedWriter(archivo1)){

            escritor.write(linea);
            escritor.newLine();
            System.out.println("-Se guardo la donacion con exito");

        }catch(IOException e){
            System.out.println("ERROR NO SE ESCRIBIO EN EL ARCHIVO");
            System.out.println(e.getMessage());
        }
    }

    public List<Donante> getDonantes() {
        return donantes;
    }

    /*public void setDonantes(List<Donante> donantes) {
        this.donantes = donantes;
    }*/

    public List<PersonalMedico> getPersonalMedico() {
        return personalMedico;
    }

    /*public void setPersonalMedico(List<PersonalMedico> personalMedico) {
        this.personalMedico = personalMedico;
    }*/

    /*public Map<String, String> getInventarioBolsas() {
        return inventarioBolsas;
    }*/

    /*public void setInventarioBolsas(Map<String, String> inventarioBolsas) {
        this.inventarioBolsas = inventarioBolsas;
    }*/
}