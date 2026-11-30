package model;

import util.Validador;

// Servicio turístico que visita lugares históricos y patrimoniales.
public class ExcursionCultural extends ServicioTuristico {

    private String lugarHistorico;

    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        setLugarHistorico(lugarHistorico);
    }

    public String getLugarHistorico() {return lugarHistorico;}

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = Validador.textoObligatorio(lugarHistorico, "lugar histórico");
    }

    @Override
    public String toString() {
        return "[Excursión Cultural]\n"
                + super.toString() + "\n"
                + "Lugar histórico: " + lugarHistorico;
    }
}
