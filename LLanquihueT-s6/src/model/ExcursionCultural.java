package model;

public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;
    private boolean incluyeGuiaLocal;

    public ExcursionCultural(String codigo, String nombre, double precioBase, String lugarHistorico, boolean incluyeGuiaLocal) {
        super(codigo, nombre, precioBase);
        this.lugarHistorico = lugarHistorico;
        this.incluyeGuiaLocal = incluyeGuiaLocal;
    }


    public void mostrarInformacion() {
        String guia = incluyeGuiaLocal ? "Sí" : "No";
        System.out.println("[EXCURSIÓN CULTURAL] Código: " + getCodigo() +
                " | Nombre: " + getNombre() +
                " | Sitio: " + lugarHistorico +
                " | Guía Local: " + guia +
                " | Precio: $" + getPrecioBase());
    }
}