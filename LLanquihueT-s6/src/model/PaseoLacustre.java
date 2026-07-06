package model;

public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;
    private double duracionHoras;

    public PaseoLacustre(String codigo, String nombre, double precioBase, String tipoEmbarcacion, double duracionHoras) {
        super(codigo, nombre, precioBase);
        this.tipoEmbarcacion = tipoEmbarcacion;
        this.duracionHoras = duracionHoras;
    }


    public void mostrarInformacion() {
        System.out.println("[PASEO LACUSTRE] Código: " + getCodigo() +
                " | Nombre: " + getNombre() +
                " | Embarcación: " + tipoEmbarcacion +
                " | Duración: " + duracionHoras + " hrs" +
                " | Precio: $" + getPrecioBase());
    }
}