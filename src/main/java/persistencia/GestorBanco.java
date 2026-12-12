package persistencia;

import modelo.Donante;
import modelo.PersonalMedico;
import java.io.*;
import java.util.*;

public class GestorBanco {

    // Una bolsa estándar para donación de sangre suele contener 450 ml
    private List<Donante> donantes = new ArrayList<>();
    private List<PersonalMedico> personalMedico = new ArrayList<>();
    private Map<String, String> inventarioBolsas = new LinkedHashMap<>(); // use linked para que respetara el orden de las lineas del archivo

    private String rutaInventario;
    private String rutaHistorial;

    public GestorBanco (String rutaInventario, String rutaHistorial){

        this.rutaInventario = rutaInventario;
        this.rutaHistorial = rutaHistorial;
    }

    // Metodo que lee el archivo de inventario
    public void cargarInventario(){

        String tipoSangre;
        String cantidadBolsas;
        //Map<String, String> recuperado = new LinkedHashMap<>(); // Use linked para que respetar el orden del archivo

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
            System.out.println("ERROR AL LEER EL INVENTARIO");
            System.out.println(e.getMessage());
        }
    }

    public void mostrarInventario(){
        // Uso una expresion lamda para dividir la llave y el valor al imprimir
        inventarioBolsas.forEach((key,value) -> {
            System.out.println("Tipo: " + key + " Bolsas disponibles: " + value);
        });
        System.out.println();
    }

    public void agregarDonante(Donante donante){
        donantes.add(donante);
    }

    public void guardarHistorialDonacion(){

        try(FileWriter archivo1 = new FileWriter(rutaHistorial, true);
            BufferedWriter escritor = new BufferedWriter(archivo1)){

            escritor.write(donantes.toString());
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

    public Map<String, String> getInventarioBolsas() {
        return inventarioBolsas;
    }

    /*public void setInventarioBolsas(Map<String, String> inventarioBolsas) {
        this.inventarioBolsas = inventarioBolsas;
    }*/
}