package util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

// Lectura genérica de archivos de texto (UTF-8).
public final class LectorArchivo {

    private LectorArchivo() {
    }

    // Lee desde disco. Solo al ejecutar el .jar usa la copia empaquetada si falta el archivo.
    public static ArrayList<String> leerLineas(Path ruta) throws IOException {
        if (Files.exists(ruta)) {
            return new ArrayList<>(Files.readAllLines(ruta, StandardCharsets.UTF_8));
        }

        String nombreArchivo = "/" + ruta.getFileName().toString();
        InputStream recurso = ejecutandoDesdeJar() ? LectorArchivo.class.getResourceAsStream(nombreArchivo) : null;
        if (recurso == null) {
            throw new IOException("no se encontró el archivo " + ruta.toAbsolutePath());
        }

        ArrayList<String> lineas = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(
                new InputStreamReader(recurso, StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                lineas.add(linea);
            }
        }
        return lineas;
    }

    private static boolean ejecutandoDesdeJar() {
        return "jar".equals(LectorArchivo.class.getResource("LectorArchivo.class").getProtocol());
    }

    // Ignora líneas vacías y comentarios (#).
    public static boolean esLineaDeDatos(String linea) {
        return !linea.trim().isEmpty() && !linea.trim().startsWith("#");
    }
}
