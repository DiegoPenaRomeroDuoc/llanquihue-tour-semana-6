package model;

import util.Validador;

// Servicio turístico de navegación por el lago.
public class PaseoLacustre extends ServicioTuristico {

    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, int duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        setTipoEmbarcacion(tipoEmbarcacion);
    }

    public String getTipoEmbarcacion() {return tipoEmbarcacion;}

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = Validador.textoObligatorio(tipoEmbarcacion, "tipo de embarcación");
    }

    @Override
    public String toString() {
        return "[Paseo Lacustre]\n"
                + super.toString() + "\n"
                + "Tipo de embarcación: " + tipoEmbarcacion;
    }
}
