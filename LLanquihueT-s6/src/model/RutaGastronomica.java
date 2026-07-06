package model;

public class RutaGastronomica extends ServicioTuristico {
    private String tipoCocina;
    private int cantidadParadas;

    public RutaGastronomica(String codigo, String nombre, double precioBase, String tipoCocina, int cantidadParadas) {
        super(codigo, nombre, precioBase);
        this.tipoCocina = tipoCocina;
        this.cantidadParadas = cantidadParadas;
    }

    public void mostrarInformacion() {
        System.out.println("[RUTA GASTRONÓMICA] Código: " + getCodigo() +
                " | Nombre: " + getNombre() +
                " | Cocina: " + tipoCocina +
                " | Paradas: " + cantidadParadas +
                " | Precio: $" + getPrecioBase());
    }
}