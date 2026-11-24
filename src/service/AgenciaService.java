package service;

import model.Guia;
import model.Persona;
import model.Proveedor;
import model.Tour;

import java.util.ArrayList;
import java.util.HashMap;

// Registro, búsqueda y filtrado de personas y tours.
// Los filtros devuelven listas nuevas; las colecciones internas no se exponen.
public class AgenciaService {

    private ArrayList<Persona> personas;
    private ArrayList<Tour> tours;
    private HashMap<String, Persona> personasPorRut; // búsqueda directa y control de duplicados

    public AgenciaService() {
        personas = new ArrayList<>();
        tours = new ArrayList<>();
        personasPorRut = new HashMap<>();
    }

    public void registrarPersona(Persona persona) {
        if (personasPorRut.containsKey(persona.getRut())) {
            throw new IllegalArgumentException("RUT duplicado " + persona.getRut()
                    + " (" + persona.getNombreCompleto() + "), no se registró");
        }
        personas.add(persona);
        personasPorRut.put(persona.getRut(), persona);
    }

    public void registrarTour(Tour tour) {
        tours.add(tour);
    }

    public ArrayList<Persona> getPersonas() {return new ArrayList<>(personas);}

    public ArrayList<Tour> getTours() {return new ArrayList<>(tours);}

    public ArrayList<Guia> listarGuias() {
        ArrayList<Guia> guias = new ArrayList<>();
        for (Persona persona : personas) {
            if (persona instanceof Guia) {
                guias.add((Guia) persona);
            }
        }
        return guias;
    }

    public ArrayList<Proveedor> listarProveedores() {
        ArrayList<Proveedor> proveedores = new ArrayList<>();
        for (Persona persona : personas) {
            if (persona instanceof Proveedor) {
                proveedores.add((Proveedor) persona);
            }
        }
        return proveedores;
    }

    // Retorna null si no existe.
    public Persona buscarPorRut(String rut) {
        return personasPorRut.get(rut);
    }

    // Retorna null si no existe o no es guía.
    public Guia buscarGuiaPorRut(String rut) {
        Persona persona = buscarPorRut(rut);
        if (persona instanceof Guia) {
            return (Guia) persona;
        }
        return null;
    }

    // Coincidencia parcial, sin distinguir mayúsculas.
    public ArrayList<Persona> buscarPorNombre(String texto) {
        ArrayList<Persona> resultado = new ArrayList<>();
        String buscado = texto.trim().toLowerCase();
        for (Persona persona : personas) {
            if (persona.getNombreCompleto().toLowerCase().contains(buscado)) {
                resultado.add(persona);
            }
        }
        return resultado;
    }

    public ArrayList<Persona> filtrarPersonasPorComuna(String comuna) {
        ArrayList<Persona> resultado = new ArrayList<>();
        for (Persona persona : personas) {
            if (persona.getDireccion().getComuna().equalsIgnoreCase(comuna.trim())) {
                resultado.add(persona);
            }
        }
        return resultado;
    }

    public ArrayList<Tour> filtrarToursPorTipo(String tipo) {
        ArrayList<Tour> resultado = new ArrayList<>();
        for (Tour tour : tours) {
            if (tour.getTipo().equalsIgnoreCase(tipo.trim())) {
                resultado.add(tour);
            }
        }
        return resultado;
    }

    public ArrayList<Tour> filtrarToursPorPrecioMaximo(int precioMaximo) {
        ArrayList<Tour> resultado = new ArrayList<>();
        for (Tour tour : tours) {
            if (tour.getPrecio() <= precioMaximo) {
                resultado.add(tour);
            }
        }
        return resultado;
    }

    public ArrayList<Tour> filtrarToursPorGuia(String rutGuia) {
        ArrayList<Tour> resultado = new ArrayList<>();
        for (Tour tour : tours) {
            if (tour.getGuia().getRut().equals(rutGuia.trim())) {
                resultado.add(tour);
            }
        }
        return resultado;
    }
}
