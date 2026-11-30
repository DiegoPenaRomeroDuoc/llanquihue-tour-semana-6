# LlanquihueTourApp

Desarrollo Orientado a Objetos I — Duoc UC · Caso Llanquihue Tour

## Descripción

Módulo para la agencia de turismo Llanquihue Tour que gestiona a las personas vinculadas a su operación (guías y proveedores) y los tours que ofrece.

El sistema:

- Lee los datos desde archivos externos (`resources/personas.txt` y `resources/tours.txt`) y los carga en colecciones (`ArrayList` y `HashMap`).
- Valida la información: los registros con datos incorrectos se informan por consola y se omiten sin detener el programa.
- Evita registros duplicados por RUT.
- Permite buscar y filtrar desde un menú por consola: listar personas, guías y proveedores; buscar por RUT o por nombre; filtrar personas por comuna y tours por tipo, precio máximo o guía a cargo.
- Incluye una versión ejecutable en `dist/LlanquihueTourApp.jar`.

## Semana 6 — Jerarquía de servicios turísticos con herencia simple

**Objetivo:** representar de forma jerárquica los tipos de servicios que ofrece la agencia (rutas gastronómicas, paseos lacustres y excursiones culturales). Los datos comunes (`nombre` y `duracionHoras`) se definen una sola vez en la superclase `ServicioTuristico`, y cada subclase agrega su propio atributo. Así, en el futuro se pueden agregar nuevos tipos de servicio sin repetir código.

**Clases creadas:**

- `model/ServicioTuristico`: superclase con `nombre` y `duracionHoras`.
- `model/RutaGastronomica`: subclase con `numeroDeParadas`.
- `model/PaseoLacustre`: subclase con `tipoEmbarcacion`.
- `model/ExcursionCultural`: subclase con `lugarHistorico`.
- `data/GestorServicios`: método `crearServiciosDePrueba()` que crea dos objetos de cada subclase.

Cada subclase usa `extends ServicioTuristico`, llama a `super(nombre, duracionHoras)` en su constructor y sobrescribe `toString()` con `@Override`, reutilizando `super.toString()`. Los setters validan los datos con `Validador`.

**Cómo verlo funcionando:** ejecutar `ui/Main` (ver *Cómo ejecutar*) y elegir la opción **11. Ver tipos de servicios** del menú. Se muestran por consola los seis servicios usando su `toString()`.

## Paquetes y clases

```
LlanquihueTourApp/
├── src/
│   ├── model/
│   │   ├── Persona.java
│   │   ├── Guia.java
│   │   ├── Proveedor.java
│   │   ├── Direccion.java
│   │   ├── Tour.java
│   │   ├── ServicioTuristico.java
│   │   ├── RutaGastronomica.java
│   │   ├── PaseoLacustre.java
│   │   └── ExcursionCultural.java
│   ├── util/
│   │   ├── Validador.java
│   │   └── LectorArchivo.java
│   ├── data/
│   │   ├── GestorDatos.java
│   │   └── GestorServicios.java
│   ├── service/
│   │   └── AgenciaService.java
│   └── ui/
│       └── Main.java
├── resources/
│   ├── personas.txt
│   └── tours.txt
└── dist/
    └── LlanquihueTourApp.jar
```

| Paquete | Clase | Rol |
|---|---|---|
| `model` | `Persona` | Clase base con RUT, nombre, apellido, teléfono y una `Direccion`. |
| | `Guia` | Hereda de `Persona`; agrega idiomas y años de experiencia. |
| | `Proveedor` | Hereda de `Persona`; agrega empresa y tipo de servicio. |
| | `Direccion` | Dirección de una persona (complemento opcional). |
| | `Tour` | Tour de la agencia; tiene un `Guia` a cargo. |
| | `ServicioTuristico` | Superclase de los servicios turísticos: nombre y duración en horas. |
| | `RutaGastronomica` | Hereda de `ServicioTuristico`; agrega número de paradas. |
| | `PaseoLacustre` | Hereda de `ServicioTuristico`; agrega tipo de embarcación. |
| | `ExcursionCultural` | Hereda de `ServicioTuristico`; agrega lugar histórico. |
| `util` | `Validador` | Reglas de validación compartidas por las clases del modelo. |
| | `LectorArchivo` | Lee un archivo de texto y devuelve sus líneas. |
| `data` | `GestorDatos` | Convierte las líneas de los archivos en objetos; recibe la ruta por parámetro. |
| `service` | `AgenciaService` | Guarda las colecciones, evita duplicados y ofrece búsquedas y filtros. |
| `ui` | `Main` | Punto de entrada: carga los datos y muestra el menú. |

Todas las clases del modelo tienen atributos privados, constructor, getters, setters y `toString()`, y validan sus datos en los setters.

**Relaciones:** `Guia` y `Proveedor` heredan de `Persona`; `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural` heredan de `ServicioTuristico`. Hay composición en `Persona` → `Direccion` y en `Tour` → `Guia`.

## Cómo ejecutar

### Desde IntelliJ IDEA

1. Clonar el repositorio: `git clone https://github.com/DiegoPenaRomeroDuoc/llanquihue-tour.git`
2. Abrir la carpeta en IntelliJ IDEA (*File → Open*) con JDK 17 o superior.
3. Verificar que `resources` esté marcada como *Resources Root* (clic derecho → *Mark Directory as*).
4. Ejecutar `src/ui/Main.java` (▶ *Run 'Main.main()'*).
5. Usar el menú escribiendo el número de la opción y presionando Enter (la opción 11 muestra la jerarquía de servicios de la Semana 6).

### Desde el .jar

Desde la carpeta del proyecto:

```bash
java -jar dist/LlanquihueTourApp.jar
```

## Autor

Diego Peña Romero
