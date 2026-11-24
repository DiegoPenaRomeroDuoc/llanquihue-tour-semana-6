package model;

import util.Validador;

// Datos comunes de las personas vinculadas a la agencia.
public class Persona {

    private String rut;
    private String nombre;
    private String apellido;
    private String telefono;
    private Direccion direccion;

    public Persona(String rut, String nombre, String apellido,
                   String telefono, Direccion direccion) {
        setRut(rut);
        setNombre(nombre);
        setApellido(apellido);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    public String getRut() {return rut;}

    public void setRut(String rut) {
        this.rut = Validador.textoObligatorio(rut, "RUT");
    }

    public String getNombre() {return nombre;}

    public void setNombre(String nombre) {
        this.nombre = Validador.textoObligatorio(nombre, "nombre");
    }

    public String getApellido() {return apellido;}

    public void setApellido(String apellido) {
        this.apellido = Validador.textoObligatorio(apellido, "apellido");
    }

    public String getTelefono() {return telefono;}

    public void setTelefono(String telefono) {
        this.telefono = Validador.textoObligatorio(telefono, "teléfono");
    }

    public Direccion getDireccion() {return direccion;}

    public void setDireccion(Direccion direccion) {
        Validador.objetoObligatorio(direccion, "dirección");
        this.direccion = direccion;
    }

    public String getNombreCompleto() {return nombre + " " + apellido;}

    public String getRol() {return "Persona";}

    @Override
    public String toString() {
        return "RUT: " + rut + "\nNombre: " + getNombreCompleto()
                + "\nTeléfono: " + telefono + "\nDirección: " + direccion;
    }
}
