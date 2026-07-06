package data;

import model.ServicioTuristico;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {
    private List<ServicioTuristico> listaServicios;

    public GestorServicios() {
        this.listaServicios = new ArrayList<>();
        cargarObjetosPrueba();
    }

    private void cargarObjetosPrueba() {
        listaServicios.add(new RutaGastronomica("RG-01", "Sabores del Lago", 65000, "Fusión Mapuche-Alemana", 3));
        listaServicios.add(new PaseoLacustre("PL-02", "Navegación al Amanecer", 30000, "Catamarán", 2.5));
        listaServicios.add(new ExcursionCultural("EC-03", "Ruta de las Iglesias", 40000, "Iglesias de Chiloé/Llanquihue", true));
        listaServicios.add(new RutaGastronomica("RG-04", "Tour de la Cerveza Artesanal", 45000, "Artesanal Alemana", 4));
        listaServicios.add(new PaseoLacustre("PL-05", "Vuelta al Lago Llanquihue", 65000, "Lancha Rápida", 4.0));
    }

    public List<ServicioTuristico> getListaServicios() {
        return listaServicios;
    }
}