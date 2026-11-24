package model;

import util.Validador;

public class Guia extends Persona {
    private String idiomas;
    private int aniosExperiencia;

    public Guia(String rut, String nombre, String apellido, String telefono,
                Direccion direccion, String idiomas, int aniosExperiencia) {
        super(rut, nombre, apellido, telefono, direccion);
        setIdiomas(idiomas);
        setAniosExperiencia(aniosExperiencia);
    }

    public String getIdiomas() {return idiomas;}

    public void setIdiomas(String idiomas) {
        this.idiomas = Validador.textoObligatorio(idiomas, "idiomas");
    }

    public int getAniosExperiencia() {return aniosExperiencia;}

    // 0 corresponde a un guía sin experiencia previa.
    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = Validador.enteroNoNegativo(aniosExperiencia, "años de experiencia");
    }

    @Override
    public String getRol() {return "Guía";}

    @Override
    public String toString() {
        return "---- Guía ----\n" + super.toString()
                + "\nIdiomas: " + idiomas
                + "\nAños de experiencia: " + aniosExperiencia;
    }
}
