package model;

import util.Validador;

// Contacto de una empresa que presta servicios a la agencia.
public class Proveedor extends Persona {
    private String empresa;
    private String tipoServicio;

    public Proveedor(String rut, String nombre, String apellido, String telefono,
                     Direccion direccion, String empresa, String tipoServicio) {
        super(rut, nombre, apellido, telefono, direccion);
        setEmpresa(empresa);
        setTipoServicio(tipoServicio);
    }

    public String getEmpresa() {return empresa;}

    public void setEmpresa(String empresa) {
        this.empresa = Validador.textoObligatorio(empresa, "empresa");
    }

    public String getTipoServicio() {return tipoServicio;}

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = Validador.textoObligatorio(tipoServicio, "tipo de servicio");
    }

    @Override
    public String getRol() {return "Proveedor";}

    @Override
    public String toString() {
        return "---- Proveedor ----\n" + super.toString()
                + "\nEmpresa: " + empresa
                + "\nServicio: " + tipoServicio;
    }
}
