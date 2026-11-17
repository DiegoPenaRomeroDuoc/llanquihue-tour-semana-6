package data;

// Se importa la clase Tour del paquete model y las clases para leer archivos
import model.Tour;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

// Se encarga de leer el archivo tours.txt y convertir cada línea en un objeto Tour.
// Formato de cada línea (separado por ; y sin espacios entre campos):
// nombre;tipo;comuna;duracionHoras;precio
public class GestorDatos {

    // Nombre del archivo y ruta relativa a la carpeta raíz del proyecto
    private static final String NOMBRE_ARCHIVO = "tours.txt";
    private static final String RUTA_ARCHIVO = "resources/" + NOMBRE_ARCHIVO;
    private static final int CANTIDAD_CAMPOS = 5;

    // Lee el archivo y devuelve un ArrayList con todos los tours válidos
    public ArrayList<Tour> cargarTours() {
        ArrayList<Tour> tours = new ArrayList<>();

        // try-with-resources: el archivo se cierra solo al terminar
        try (InputStream entrada = abrirArchivo();
             BufferedReader lector = new BufferedReader(
                     new InputStreamReader(entrada, StandardCharsets.UTF_8))) {

            String linea;
            int numeroLinea = 0;

            // 1. Se lee el archivo línea por línea
            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                // las líneas vacías se saltan
                if (linea.trim().isEmpty()) {
                    continue;
                }

                // 2. Se separan los datos con split(";")
                String[] partes = linea.split(";");

                if (partes.length != CANTIDAD_CAMPOS) {
                    System.out.println("Línea " + numeroLinea + " omitida: se esperaban "
                            + CANTIDAD_CAMPOS + " campos -> " + linea);
                    continue;
                }

                try {
                    // 3. Se crea el objeto Tour (parseInt convierte texto a número)
                    Tour tour = new Tour(
                            partes[0],
                            partes[1],
                            partes[2],
                            Integer.parseInt(partes[3].trim()),
                            Integer.parseInt(partes[4].trim()));

                    // 4. Se agrega el objeto al ArrayList
                    tours.add(tour);

                } catch (NumberFormatException e) {
                    // duración o precio no son números
                    System.out.println("Línea " + numeroLinea + " omitida: número inválido -> " + linea);
                } catch (IllegalArgumentException e) {
                    // algún dato no pasó las validaciones de Tour
                    System.out.println("Línea " + numeroLinea + " omitida: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo " + RUTA_ARCHIVO + ": " + e.getMessage());
        }

        return tours;
    }

    // Busca tours.txt: primero como recurso del proyecto (carpeta resources marcada
    // como Resources Root) y si no, como archivo en la carpeta resources/
    private InputStream abrirArchivo() throws IOException {
        InputStream recurso = GestorDatos.class.getResourceAsStream("/" + NOMBRE_ARCHIVO);
        if (recurso != null) {
            return recurso;
        }
        File archivo = new File(RUTA_ARCHIVO);
        if (archivo.exists()) {
            return new FileInputStream(archivo);
        }
        throw new IOException("no se encontró " + archivo.getAbsolutePath());
    }
}
