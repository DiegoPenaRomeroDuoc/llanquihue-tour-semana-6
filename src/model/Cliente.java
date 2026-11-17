package model;

// Un cliente ES una PERSONA.
// Agrega los datos propios de un cliente de la agencia.
public class Cliente extends Persona {

    private String tourContratado;
    private int cantidadPasajeros;

    //Constructor: super envia los datos comunes a la clase persona
    //Luego se guardan los datos propios del cliente
    public Cliente(String rut, String nombre, String apellido, String telefono,
                   Direccion direccion, String tourContratado, int cantidadPasajeros) {
        super(rut,nombre,apellido,telefono,direccion);
        setTourContratado(tourContratado);
        setCantidadPasajeros(cantidadPasajeros);
    }

    public String getTourContratado() {return tourContratado;}

    public void setTourContratado(String tourContratado) {
        this.tourContratado = Validador.textoObligatorio(tourContratado, "tour contratado");
    }

    public int getCantidadPasajeros() {return cantidadPasajeros;}

    public void setCantidadPasajeros(int cantidadPasajeros) {
        this.cantidadPasajeros = Validador.enteroPositivo(cantidadPasajeros, "cantidad de pasajeros");
    }

    //toString reutiliza el de persona con super y añade lo propio
    @Override
    public String toString() {
        return "---- Cliente ---\n" + super.toString()
                + "\nTour contratado: " + tourContratado
                + "\nPasajeros: " + cantidadPasajeros;
    }
}
