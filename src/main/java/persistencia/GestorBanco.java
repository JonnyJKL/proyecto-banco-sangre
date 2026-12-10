package persistencia;

import modelo.Donante;
import modelo.PersonalMedico;

import java.io.*;
import java.util.*;

public class GestorBanco {

    // Una bolsa estándar para donación de sangre suele contener 450 ml
    public List<Donante> donantes = new ArrayList<>();
    public List<PersonalMedico> personalMedico = new ArrayList<>();
    public Map<String, String> inventarioBolsas = new LinkedHashMap<>(); // use linked para que respetara el orden del archivo

    // Metodo que lee el archivo de inventario
    public void cargarInventario(){

        String tipoSangre;
        String cantidadBolsas;
        //Map<String, String> recuperado = new LinkedHashMap<>(); // Use linked para que respetar el orden del archivo

        try(FileReader archivo2 = new FileReader("inventario.txt");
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
        //System.out.println("ITERANDO LOS ELEMENTOS POR SEPARADO");
        inventarioBolsas.forEach((key,value) -> {
            System.out.println("Tipo: " + key + " Bolsas disponibles: " + value);
        });
        System.out.println();
    }

    public void guardarDonante(Donante donante){
        donantes.add(donante);
    }

    public void guardarDonacion(){

        try(FileWriter archivo1 = new FileWriter("historial_donaciones.txt", true);
            BufferedWriter escritor = new BufferedWriter(archivo1)){

            escritor.write(donantes.toString());
            escritor.newLine();
            //escritor.newLine();
            System.out.println("Se logro");

        }catch(IOException e){
            System.out.println("ERROR NO SE ESCRIBIO EN EL ARCHIVO");
            System.out.println(e.getMessage());
        }
    }
}