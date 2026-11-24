package model;

import util.Validador;

public class Tour {

    private String nombre;
    private String tipo;        // gastronomico, lacustre, cultural o personalizado
    private String comuna;
    private int duracionHoras;
    private int precio;         // por persona, en CLP
    private Guia guia;

    public Tour(String nombre, String tipo, String comuna, int duracionHoras, int precio, Guia guia) {
        setNombre(nombre);
        setTipo(tipo);
        setComuna(comuna);
        setDuracionHoras(duracionHoras);
        setPrecio(precio);
        setGuia(guia);
    }

    public String getNombre() {return nombre;}

    public void setNombre(String nombre) {
        this.nombre = Validador.textoObligatorio(nombre, "nombre del tour");
    }

    public String getTipo() {return tipo;}

    public void setTipo(String tipo) {
        this.tipo = Validador.textoObligatorio(tipo, "tipo");
    }

    public String getComuna() {return comuna;}

    public void setComuna(String comuna) {
        this.comuna = Validador.textoObligatorio(comuna, "comuna");
    }

    public int getDuracionHoras() {return duracionHoras;}

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = Validador.enteroPositivo(duracionHoras, "duración");
    }

    public int getPrecio() {return precio;}

    public void setPrecio(int precio) {
        this.precio = Validador.enteroPositivo(precio, "precio");
    }

    public Guia getGuia() {return guia;}

    public void setGuia(Guia guia) {
        Validador.objetoObligatorio(guia, "guía");
        this.guia = guia;
    }

    @Override
    public String toString() {
        return nombre + " | Tipo: " + tipo + " | Comuna: " + comuna
                + " | Duración: " + duracionHoras + " h | Precio: " + formatearPrecio(precio)
                + " | Guía: " + guia.getNombreCompleto();
    }

    // 25000 -> $25.000
    public static String formatearPrecio(int monto) {
        return "$" + String.format("%,d", monto).replace(',', '.');
    }
}
