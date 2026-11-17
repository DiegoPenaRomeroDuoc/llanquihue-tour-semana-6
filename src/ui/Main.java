package ui;

// Se importan las clases de los paquetes data y model
import data.GestorDatos;
import model.Tour;

import java.util.ArrayList;

// Clase principal, aquí se ejecuta el programa
public class Main {

    public static void main(String[] args) {

        // Se cargan los tours desde resources/tours.txt
        GestorDatos gestor = new GestorDatos();
        ArrayList<Tour> tours = gestor.cargarTours();

        System.out.println("===== LLANQUIHUE TOUR - CATÁLOGO DE TOURS =====");
        System.out.println("Tours cargados desde el archivo: " + tours.size());

        // 1. Recorrido: se muestran todos los elementos de la colección
        System.out.println();
        System.out.println("=== 1. TODOS LOS TOURS ===");
        for (Tour tour : tours) {
            System.out.println(tour); // println llama automáticamente a toString
        }

        // 2. Filtrado: solo los tours de tipo gastronómico
        String tipoBuscado = "gastronomico";
        ArrayList<Tour> filtradosPorTipo = new ArrayList<>();
        for (Tour tour : tours) {
            if (tour.getTipo().equals(tipoBuscado)) {
                filtradosPorTipo.add(tour);
            }
        }

        // 3. Se imprimen los resultados filtrados
        System.out.println();
        System.out.println("=== 2. TOURS DE TIPO \"" + tipoBuscado.toUpperCase() + "\" ===");
        mostrarLista(filtradosPorTipo);

        // Filtrado adicional: tours con precio menor o igual a $30.000
        int precioMaximo = 30000;
        ArrayList<Tour> filtradosPorPrecio = new ArrayList<>();
        for (Tour tour : tours) {
            if (tour.getPrecio() <= precioMaximo) {
                filtradosPorPrecio.add(tour);
            }
        }
        System.out.println();
        System.out.println("=== 3. TOURS CON PRECIO HASTA " + Tour.formatearPrecio(precioMaximo) + " ===");
        mostrarLista(filtradosPorPrecio);

        // Búsqueda: se recorre la lista hasta encontrar el tour por su nombre
        String nombreBuscado = "Navegacion Lago Llanquihue";
        Tour encontrado = null;
        for (Tour tour : tours) {
            if (tour.getNombre().equalsIgnoreCase(nombreBuscado)) {
                encontrado = tour;
                break; // se detiene al encontrarlo
            }
        }
        System.out.println();
        System.out.println("=== 4. BÚSQUEDA POR NOMBRE: \"" + nombreBuscado + "\" ===");
        if (encontrado != null) {
            System.out.println("Encontrado -> " + encontrado);
        } else {
            System.out.println("No existe un tour con ese nombre.");
        }
    }

    // Muestra una lista de tours, o un aviso si está vacía (evita repetir este código)
    private static void mostrarLista(ArrayList<Tour> lista) {
        if (lista.isEmpty()) {
            System.out.println("No hay tours que cumplan la condición.");
            return;
        }
        for (Tour tour : lista) {
            System.out.println(tour);
        }
        System.out.println("Total: " + lista.size() + " tour(s)");
    }
}
