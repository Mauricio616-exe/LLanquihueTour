package ui;

import data.GestorServicios;
import model.ServicioTuristico;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("              LLANQUIHUE TOUR APP                ");
        System.out.println("=================================================\n");

        GestorServicios gestor = new GestorServicios();

        System.out.println(">>> catálogo de servicios <<<\n");

        for (ServicioTuristico servicio : gestor.getListaServicios()) {

            servicio.mostrarInformacion();
            System.out.println("-------------------------------------------------");
        }


    }
}