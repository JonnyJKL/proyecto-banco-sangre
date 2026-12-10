package pruebas_no_formales;

import persistencia.GestorBanco;

public class AppPruebasLeerInventario {
    public static void main(String[] args) {

        GestorBanco gestorB = new GestorBanco();

        gestorB.cargarInventario();
    }
}
