package pruebas_no_formales;

import persistencia.GestorBanco;

public class AppPruebasGestorBanco {
    public static void main(String[] args) {

        GestorBanco gb = new GestorBanco("inventario.txt","historial_donaciones.txt");

        gb.cargarInventario();
    }
}
