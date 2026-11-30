package model;

import util.Validador;

// Servicio turístico que recorre locales gastronómicos de la zona.
public class RutaGastronomica extends ServicioTuristico {

    private int numeroDeParadas;

    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        setNumeroDeParadas(numeroDeParadas);
    }

    public int getNumeroDeParadas() {return numeroDeParadas;}

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = Validador.enteroPositivo(numeroDeParadas, "número de paradas");
    }

    @Override
    public String toString() {
        return "[Ruta Gastronómica]\n"
                + super.toString() + "\n"
                + "Número de paradas: " + numeroDeParadas;
    }
}
