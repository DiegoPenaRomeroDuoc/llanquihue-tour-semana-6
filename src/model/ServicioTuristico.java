package model;

import util.Validador;

// Superclase de los servicios turísticos: datos comunes a todos los servicios.
public class ServicioTuristico {

    private String nombre;
    private int duracionHoras;

    public ServicioTuristico(String nombre, int duracionHoras) {
        setNombre(nombre);
        setDuracionHoras(duracionHoras);
    }

    public String getNombre() {return nombre;}

    public void setNombre(String nombre) {
        this.nombre = Validador.textoObligatorio(nombre, "nombre del servicio");
    }

    public int getDuracionHoras() {return duracionHoras;}

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = Validador.enteroPositivo(duracionHoras, "duración en horas");
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + "\n"
                + "Duración: " + duracionHoras + (duracionHoras == 1 ? " hora" : " horas");
    }
}
