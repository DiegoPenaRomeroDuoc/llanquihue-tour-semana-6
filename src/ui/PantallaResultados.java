package ui;

import model.Guia;
import model.Persona;
import model.Proveedor;
import model.ServicioTuristico;
import model.Tour;

import java.util.ArrayList;

// Impresión por consola de listados y resultados de búsqueda.
public class PantallaResultados {

    public void mostrarPersonas(String titulo, ArrayList<Persona> lista) {
        System.out.println("=== " + titulo.toUpperCase() + " ===");
        if (lista.isEmpty()) {
            System.out.println("No se encontraron personas.");
            return;
        }
        for (Persona persona : lista) {
            System.out.println("- " + persona.getRol() + ": " + persona.getNombreCompleto()
                    + " | RUT: " + persona.getRut()
                    + " | Comuna: " + persona.getDireccion().getComuna());
        }
        System.out.println("Total: " + lista.size());
    }

    public void mostrarGuias(ArrayList<Guia> guias) {
        System.out.println("=== GUÍAS ===");
        for (Guia guia : guias) {
            System.out.println(guia);
            System.out.println();
        }
        System.out.println("Total: " + guias.size() + " guías");
    }

    public void mostrarProveedores(ArrayList<Proveedor> proveedores) {
        System.out.println("=== PROVEEDORES ===");
        for (Proveedor proveedor : proveedores) {
            System.out.println(proveedor);
            System.out.println();
        }
        System.out.println("Total: " + proveedores.size() + " proveedores");
    }

    public void mostrarTours(String titulo, ArrayList<Tour> lista) {
        System.out.println("=== " + titulo.toUpperCase() + " ===");
        if (lista.isEmpty()) {
            System.out.println("No se encontraron tours.");
            return;
        }
        for (Tour tour : lista) {
            System.out.println("- " + tour);
        }
        System.out.println("Total: " + lista.size() + " tours");
    }

    public void mostrarServicios(ServicioTuristico[] servicios) {
        System.out.println("=== SERVICIOS TURÍSTICOS ===");
        for (ServicioTuristico servicio : servicios) {
            System.out.println(servicio);
            System.out.println();
        }
        System.out.println("Total: " + servicios.length + " servicios");
    }
}
