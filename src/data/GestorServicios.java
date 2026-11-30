package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

// Crea las instancias de prueba de la jerarquía de servicios turísticos.
public class GestorServicios {

    // Devuelve dos servicios de cada subclase, referenciados como ServicioTuristico.
    public ServicioTuristico[] crearServiciosDePrueba() {
        return new ServicioTuristico[] {
                new RutaGastronomica("Sabores de Frutillar", 4, 5),
                new RutaGastronomica("Kuchen y tradición alemana", 3, 4),
                new PaseoLacustre("Atardecer en el lago Llanquihue", 2, "Catamarán"),
                new PaseoLacustre("Kayak por la costanera de Puerto Varas", 1, "Kayak doble"),
                new ExcursionCultural("Herencia colona", 3, "Museo Colonial Alemán de Frutillar"),
                new ExcursionCultural("Iglesias patrimoniales", 2, "Iglesia del Sagrado Corazón de Puerto Varas")
        };
    }
}
