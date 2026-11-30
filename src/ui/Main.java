package ui;

import data.GestorDatos;
import data.GestorServicios;
import model.Guia;
import model.Persona;
import model.Proveedor;
import model.ServicioTuristico;
import model.Tour;
import service.AgenciaService;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final Path RUTA_PERSONAS = Paths.get("resources", "personas.txt");
    private static final Path RUTA_TOURS = Paths.get("resources", "tours.txt");

    private static final Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {
        AgenciaService agencia = new AgenciaService();
        cargarDatos(agencia);

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            System.out.println();

            switch (opcion) {
                case 1:
                    mostrarPersonas("Personas registradas", agencia.getPersonas());
                    break;
                case 2:
                    mostrarGuias(agencia.listarGuias());
                    break;
                case 3:
                    mostrarProveedores(agencia.listarProveedores());
                    break;
                case 4:
                    buscarPorRut(agencia);
                    break;
                case 5:
                    String texto = leerTexto("Nombre o apellido a buscar: ");
                    mostrarPersonas("Resultados para \"" + texto + "\"", agencia.buscarPorNombre(texto));
                    break;
                case 6:
                    String comuna = leerTexto("Comuna: ");
                    mostrarPersonas("Personas en " + comuna, agencia.filtrarPersonasPorComuna(comuna));
                    break;
                case 7:
                    mostrarTours("Todos los tours", agencia.getTours());
                    break;
                case 8:
                    String tipo = leerTexto("Tipo (gastronomico, lacustre, cultural, personalizado): ");
                    mostrarTours("Tours de tipo " + tipo, agencia.filtrarToursPorTipo(tipo));
                    break;
                case 9:
                    int maximo = leerEntero("Precio máximo: ");
                    mostrarTours("Tours hasta " + Tour.formatearPrecio(maximo), agencia.filtrarToursPorPrecioMaximo(maximo));
                    break;
                case 10:
                    String rutGuia = leerTexto("RUT del guía: ");
                    mostrarTours("Tours a cargo del guía " + rutGuia, agencia.filtrarToursPorGuia(rutGuia));
                    break;
                case 11:
                    mostrarServicios(new GestorServicios().crearServiciosDePrueba());
                    break;
                case 0:
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opción no válida, intenta de nuevo.");
            }
        } while (opcion != 0);
    }

    private static void cargarDatos(AgenciaService agencia) {
        GestorDatos gestor = new GestorDatos();

        System.out.println("========== LLANQUIHUE TOUR ==========");
        System.out.println("Cargando datos...");

        for (Persona persona : gestor.cargarPersonas(RUTA_PERSONAS)) {
            try {
                agencia.registrarPersona(persona);
            } catch (IllegalArgumentException e) {
                System.out.println("  [!] " + e.getMessage());
            }
        }

        // Los tours se cargan al final porque referencian guías por RUT.
        for (Tour tour : gestor.cargarTours(RUTA_TOURS, agencia)) {
            agencia.registrarTour(tour);
        }

        System.out.println("Personas registradas: " + agencia.getPersonas().size()
                + " (" + agencia.listarGuias().size() + " guías, "
                + agencia.listarProveedores().size() + " proveedores)");
        System.out.println("Tours registrados: " + agencia.getTours().size());
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("============ MENÚ PRINCIPAL ============");
        System.out.println(" PERSONAS");
        System.out.println("  1. Listar todas las personas");
        System.out.println("  2. Listar guías");
        System.out.println("  3. Listar proveedores");
        System.out.println("  4. Buscar persona por RUT");
        System.out.println("  5. Buscar persona por nombre");
        System.out.println("  6. Filtrar personas por comuna");
        System.out.println(" TOURS");
        System.out.println("  7. Listar todos los tours");
        System.out.println("  8. Filtrar tours por tipo");
        System.out.println("  9. Filtrar tours por precio máximo");
        System.out.println(" 10. Ver tours de un guía");
        System.out.println(" SERVICIOS TURÍSTICOS");
        System.out.println(" 11. Ver tipos de servicios (rutas, paseos, excursiones)");
        System.out.println("  0. Salir");
        System.out.println("========================================");
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (!teclado.hasNextLine()) {
                return 0;
            }
            String entrada = teclado.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Debes ingresar un número. Escribiste: \"" + entrada + "\"");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            if (!teclado.hasNextLine()) {
                return "";
            }
            String entrada = teclado.nextLine().trim();
            if (!entrada.isEmpty()) {
                return entrada;
            }
            System.out.println("El texto no puede quedar vacío.");
        }
    }

    private static void buscarPorRut(AgenciaService agencia) {
        String rut = leerTexto("RUT (ej: 12.345.678-9): ");
        Persona persona = agencia.buscarPorRut(rut);
        if (persona == null) {
            System.out.println("No hay ninguna persona registrada con el RUT " + rut);
        } else {
            System.out.println(persona);
        }
    }

    private static void mostrarPersonas(String titulo, ArrayList<Persona> lista) {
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

    private static void mostrarGuias(ArrayList<Guia> guias) {
        System.out.println("=== GUÍAS ===");
        for (Guia guia : guias) {
            System.out.println(guia);
            System.out.println();
        }
        System.out.println("Total: " + guias.size() + " guías");
    }

    private static void mostrarProveedores(ArrayList<Proveedor> proveedores) {
        System.out.println("=== PROVEEDORES ===");
        for (Proveedor proveedor : proveedores) {
            System.out.println(proveedor);
            System.out.println();
        }
        System.out.println("Total: " + proveedores.size() + " proveedores");
    }

    private static void mostrarTours(String titulo, ArrayList<Tour> lista) {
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

    private static void mostrarServicios(ServicioTuristico[] servicios) {
        System.out.println("=== SERVICIOS TURÍSTICOS ===");
        for (ServicioTuristico servicio : servicios) {
            System.out.println(servicio);
            System.out.println();
        }
        System.out.println("Total: " + servicios.length + " servicios");
    }
}
