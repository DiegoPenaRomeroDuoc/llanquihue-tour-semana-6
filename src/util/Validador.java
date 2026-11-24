package util;

// Reglas de validación compartidas por las clases del modelo.
public final class Validador {

    private Validador() {
    }

    // Devuelve el texto sin espacios al inicio ni al final.
    public static String textoObligatorio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacío");
        }
        return valor.trim();
    }

    public static int enteroPositivo(int valor, String campo) {
        if (valor <= 0) {
            throw new IllegalArgumentException("El campo " + campo + " debe ser mayor que 0");
        }
        return valor;
    }

    public static int enteroNoNegativo(int valor, String campo) {
        if (valor < 0) {
            throw new IllegalArgumentException("El campo " + campo + " no puede ser negativo");
        }
        return valor;
    }

    public static void objetoObligatorio(Object valor, String campo) {
        if (valor == null) {
            throw new IllegalArgumentException("El campo " + campo + " no puede ser nulo");
        }
    }

    public static int convertirEntero(String valor, String campo) {
        try {
            return Integer.parseInt(textoObligatorio(valor, campo));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo " + campo + " debe ser un número: " + valor);
        }
    }
}
