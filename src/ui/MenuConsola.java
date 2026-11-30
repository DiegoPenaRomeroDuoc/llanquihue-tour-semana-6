package ui;

import data.GestorDatos;
import data.GestorServicios;
import model.Persona;
import model.Tour;
import service.AgenciaService;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

// Menú por consola: carga los datos y atiende las opciones del usuario.
public class MenuConsola {

    private static final Path RUTA_PERSONAS = Paths.get("resources", "personas.txt");
    private static final Path RUTA_TOURS = Paths.get("resources", "tours.txt");

    private final Scanner teclado = new Scanner(System.in);

    private final AgenciaService agencia;
    private final PantallaResultados pantalla = new PantallaResultados();

    public MenuConsola(AgenciaService agencia) {
        this.agencia = agencia;
    }

    // Carga los datos y muestra el menú hasta que el usuario elige salir.
    public void iniciar() {
        cargarDatos();

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            System.out.println();

            switch (opcion) {
                case 1:
                    pantalla.mostrarPersonas("Personas registradas", agencia.getPersonas());
                    break;
                case 2:
                    pantalla.mostrarGuias(agencia.listarGuias());
                    break;
                case 3:
                    pantalla.mostrarProveedores(agencia.listarProveedores());
                    break;
                case 4:
                    buscarPorRut();
                    break;
                case 5:
                    String texto = leerTexto("Nombre o apellido a buscar: ");
                    pantalla.mostrarPersonas("Resultados para \"" + texto + "\"", agencia.buscarPorNombre(texto));
                    break;
                case 6:
                    String comuna = leerTexto("Comuna: ");
                    pantalla.mostrarPersonas("Personas en " + comuna, agencia.filtrarPersonasPorComuna(comuna));
                    break;
                case 7:
                    pantalla.mostrarTours("Todos los tours", agencia.getTours());
                    break;
                case 8:
                    String tipo = leerTexto("Tipo (gastronomico, lacustre, cultural, personalizado): ");
                    pantalla.mostrarTours("Tours de tipo " + tipo, agencia.filtrarToursPorTipo(tipo));
                    break;
                case 9:
                    int maximo = leerEntero("Precio máximo: ");
                    pantalla.mostrarTours("Tours hasta " + Tour.formatearPrecio(maximo), agencia.filtrarToursPorPrecioMaximo(maximo));
                    break;
                case 10:
                    String rutGuia = leerTexto("RUT del guía: ");
                    pantalla.mostrarTours("Tours a cargo del guía " + rutGuia, agencia.filtrarToursPorGuia(rutGuia));
                    break;
                case 11:
                    pantalla.mostrarServicios(new GestorServicios().crearServiciosDePrueba());
                    break;
                case 0:
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opción no válida, intenta de nuevo.");
            }
        } while (opcion != 0);
    }

    private void cargarDatos() {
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

    private void mostrarMenu() {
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

    private int leerEntero(String mensaje) {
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

    private String leerTexto(String mensaje) {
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

    private void buscarPorRut() {
        String rut = leerTexto("RUT (ej: 12.345.678-9): ");
        Persona persona = agencia.buscarPorRut(rut);
        if (persona == null) {
            System.out.println("No hay ninguna persona registrada con el RUT " + rut);
        } else {
            System.out.println(persona);
        }
    }

}
