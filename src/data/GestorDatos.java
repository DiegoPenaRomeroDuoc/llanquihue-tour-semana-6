package data;

import model.Direccion;
import model.Guia;
import model.Persona;
import model.Proveedor;
import model.Tour;
import service.AgenciaService;
import util.LectorArchivo;
import util.Validador;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

// Convierte las líneas de los archivos de datos en objetos del modelo.
public class GestorDatos {

    private static final String SEPARADOR = ";";
    private static final int CAMPOS_PERSONA = 12;
    private static final int CAMPOS_TOUR = 6;

    // TIPO;rut;nombre;apellido;telefono;calle;numero;complemento;comuna;region;dato1;dato2
    // GUIA: idiomas;aniosExperiencia | PROVEEDOR: empresa;tipoServicio
    public ArrayList<Persona> cargarPersonas(Path ruta) {
        ArrayList<Persona> personas = new ArrayList<>();
        ArrayList<String> lineas = leerArchivo(ruta);

        for (int i = 0; i < lineas.size(); i++) {
            String linea = lineas.get(i);
            if (!LectorArchivo.esLineaDeDatos(linea)) {
                continue;
            }
            try {
                personas.add(crearPersona(linea));
            } catch (IllegalArgumentException e) {
                System.out.println("  [!] " + ruta.getFileName() + " línea " + (i + 1) + " omitida: " + e.getMessage());
            }
        }
        return personas;
    }

    // nombre;tipo;comuna;duracionHoras;precio;rutGuia
    // Requiere que los guías ya estén registrados en la agencia.
    public ArrayList<Tour> cargarTours(Path ruta, AgenciaService agencia) {
        ArrayList<Tour> tours = new ArrayList<>();
        ArrayList<String> lineas = leerArchivo(ruta);

        for (int i = 0; i < lineas.size(); i++) {
            String linea = lineas.get(i);
            if (!LectorArchivo.esLineaDeDatos(linea)) {
                continue;
            }
            try {
                tours.add(crearTour(linea, agencia));
            } catch (IllegalArgumentException e) {
                System.out.println("  [!] " + ruta.getFileName() + " línea " + (i + 1) + " omitida: " + e.getMessage());
            }
        }
        return tours;
    }

    private ArrayList<String> leerArchivo(Path ruta) {
        try {
            return LectorArchivo.leerLineas(ruta);
        } catch (IOException e) {
            System.out.println("  [!] No se pudo leer " + ruta + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private Persona crearPersona(String linea) {
        // -1 conserva campos vacíos, como un complemento sin datos.
        String[] p = linea.split(SEPARADOR, -1);
        if (p.length != CAMPOS_PERSONA) {
            throw new IllegalArgumentException("se esperaban " + CAMPOS_PERSONA + " campos y hay " + p.length);
        }

        Direccion direccion = new Direccion(p[5], p[6], p[7], p[8], p[9]);
        String tipo = p[0].trim();

        if (tipo.equalsIgnoreCase("GUIA")) {
            int anios = Validador.convertirEntero(p[11], "años de experiencia");
            return new Guia(p[1], p[2], p[3], p[4], direccion, p[10], anios);
        } else if (tipo.equalsIgnoreCase("PROVEEDOR")) {
            return new Proveedor(p[1], p[2], p[3], p[4], direccion, p[10], p[11]);
        } else {
            throw new IllegalArgumentException("tipo de persona desconocido: " + tipo);
        }
    }

    private Tour crearTour(String linea, AgenciaService agencia) {
        String[] p = linea.split(SEPARADOR, -1);
        if (p.length != CAMPOS_TOUR) {
            throw new IllegalArgumentException("se esperaban " + CAMPOS_TOUR + " campos y hay " + p.length);
        }

        int duracion = Validador.convertirEntero(p[3], "duración");
        int precio = Validador.convertirEntero(p[4], "precio");
        Guia guia = agencia.buscarGuiaPorRut(p[5].trim());
        if (guia == null) {
            throw new IllegalArgumentException("no existe un guía con RUT " + p[5].trim());
        }
        return new Tour(p[0], p[1], p[2], duracion, precio, guia);
    }
}
