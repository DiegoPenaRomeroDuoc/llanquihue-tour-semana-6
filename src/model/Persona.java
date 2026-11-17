package model;

//Clase base: guarda los datos comunes de cualquier persona de la agencia.
//Cliente y guia heredan esta clase.
public class Persona {

    //encapsulamiento// atributos privados
    private String rut;
    private String nombre;
    private String apellido;
    private String telefono;
    private Direccion direccion;

    //Constructor recibe los datos y guarda usando los setters
    public Persona(String rut, String nombre, String apellido,
                   String telefono, Direccion direccion) {
        setRut(rut);
        setNombre(nombre);
        setApellido(apellido);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    //Getters y Setters
    //Las validaciones ahora se delegan a la clase Validador (principio DRY)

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

    //toString: muestra cada dato en su propia línea
    @Override
    public String toString() {
        return "RUT: " + rut + "\nNombre: " + nombre + " " + apellido
                + "\nTeléfono: " + telefono + "\nDirección: " + direccion;
    }
}
