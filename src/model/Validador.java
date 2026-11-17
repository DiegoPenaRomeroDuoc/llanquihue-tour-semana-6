package model;

// Clase utilitaria: centraliza las reglas de validación de todo el modelo.
// Aplica el principio DRY (Don't Repeat Yourself): antes la revisión de "texto vacío"
// estaba repetida en Persona, Direccion, Cliente y Guia. Ahora, si una regla cambia
// (por ejemplo, un largo mínimo), se modifica solo aquí.
public final class Validador {

    // Constructor privado: no se crean objetos Validador, solo se usan sus métodos estáticos
    private Validador() {
    }

    // El texto no puede ser nulo ni estar vacío. Devuelve el texto sin espacios extra.
    public static String textoObligatorio(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacío");
        }
        return valor.trim();
    }

    // El número debe ser mayor que 0 (ej: pasajeros, precio, duración)
    public static int enteroPositivo(int valor, String campo) {
        if (valor <= 0) {
            throw new IllegalArgumentException("El campo " + campo + " debe ser mayor que 0");
        }
        return valor;
    }

    // El número puede ser 0, pero no negativo (ej: años de experiencia)
    public static int enteroNoNegativo(int valor, String campo) {
        if (valor < 0) {
            throw new IllegalArgumentException("El campo " + campo + " no puede ser negativo");
        }
        return valor;
    }

    // El objeto no puede ser nulo (ej: la dirección de una persona)
    public static void objetoObligatorio(Object valor, String campo) {
        if (valor == null) {
            throw new IllegalArgumentException("El campo " + campo + " no puede ser nulo");
        }
    }
}
