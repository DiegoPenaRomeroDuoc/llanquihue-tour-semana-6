package model;

// Representa un tour ofrecido por la agencia Llanquihue Tour.
// Cada objeto Tour se crea a partir de una línea del archivo tours.txt
public class Tour {

    // encapsulamiento // atributos privados
    private String nombre;      // nombre del tour
    private String tipo;        // gastronomico, lacustre, cultural o personalizado
    private String comuna;      // comuna donde se realiza
    private int duracionHoras;  // duración en horas
    private int precio;         // precio por persona en pesos chilenos

    // Constructor: recibe los datos y los guarda usando los setters (así se validan)
    public Tour(String nombre, String tipo, String comuna, int duracionHoras, int precio) {
        setNombre(nombre);
        setTipo(tipo);
        setComuna(comuna);
        setDuracionHoras(duracionHoras);
        setPrecio(precio);
    }

    // Getters y Setters
    // Las validaciones se delegan a la clase Validador (sin repetir código)

    public String getNombre() {return nombre;}

    public void setNombre(String nombre) {
        this.nombre = Validador.textoObligatorio(nombre, "nombre");
    }

    public String getTipo() {return tipo;}

    // el tipo se guarda en minúsculas para que el filtrado no dependa de mayúsculas
    public void setTipo(String tipo) {
        this.tipo = Validador.textoObligatorio(tipo, "tipo").toLowerCase();
    }

    public String getComuna() {return comuna;}

    public void setComuna(String comuna) {
        this.comuna = Validador.textoObligatorio(comuna, "comuna");
    }

    public int getDuracionHoras() {return duracionHoras;}

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = Validador.enteroPositivo(duracionHoras, "duración");
    }

    public int getPrecio() {return precio;}

    public void setPrecio(int precio) {
        this.precio = Validador.enteroPositivo(precio, "precio");
    }

    // toString: muestra el tour en una línea legible
    @Override
    public String toString() {
        return nombre + " | Tipo: " + tipo + " | Comuna: " + comuna
                + " | Duración: " + duracionHoras + " h | Precio: " + formatearPrecio(precio);
    }

    // Da formato chileno al precio: 25000 -> $25.000 (la salida es lo que ve el usuario)
    public static String formatearPrecio(int monto) {
        return "$" + String.format("%,d", monto).replace(',', '.');
    }
}
