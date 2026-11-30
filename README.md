# LlanquihueTourApp

Actividad formativa Semana 6 — Desarrollo Orientado a Objetos I (Duoc UC)
**"Creando jerarquías de clases con herencia simple"** · Caso Llanquihue Tour

## Descripción

Módulo para la agencia de turismo Llanquihue Tour que gestiona a las personas vinculadas a su operación (guías y proveedores) y los tours que ofrece.

El sistema:

- Lee los datos desde archivos externos (`resources/personas.txt` y `resources/tours.txt`) y los carga en colecciones (`ArrayList` y `HashMap`).
- Valida la información: los registros con datos incorrectos se informan por consola y se omiten sin detener el programa.
- Evita registros duplicados por RUT.
- Permite buscar y filtrar desde un menú por consola: listar personas, guías y proveedores; buscar por RUT o por nombre; filtrar personas por comuna y tours por tipo, precio máximo o guía a cargo.
- Representa los tipos de servicios turísticos de la agencia (rutas gastronómicas, paseos lacustres y excursiones culturales) con una jerarquía de clases: `ServicioTuristico` guarda el nombre y la duración, y cada tipo agrega su propio dato.
- Incluye una versión ejecutable en `dist/LlanquihueTourApp.jar`.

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
│       ├── Main.java
│       ├── MenuConsola.java
│       └── PantallaResultados.java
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
| | `ServicioTuristico` | Nombre y duración de un servicio turístico. |
| | `RutaGastronomica` | Hereda de `ServicioTuristico`; agrega número de paradas. |
| | `PaseoLacustre` | Hereda de `ServicioTuristico`; agrega tipo de embarcación. |
| | `ExcursionCultural` | Hereda de `ServicioTuristico`; agrega lugar histórico. |
| `util` | `Validador` | Reglas de validación compartidas por las clases del modelo. |
| | `LectorArchivo` | Lee un archivo de texto y devuelve sus líneas. |
| `data` | `GestorDatos` | Convierte las líneas de los archivos en objetos; recibe la ruta por parámetro. |
| `service` | `AgenciaService` | Guarda las colecciones, evita duplicados y ofrece búsquedas y filtros. |
| `ui` | `Main` | Punto de entrada del programa. |
| | `MenuConsola` | Carga los datos y muestra el menú. |
| | `PantallaResultados` | Imprime los listados y resultados de búsqueda. |

Las clases del modelo validan sus datos en los setters usando `Validador`.

**Relaciones:** `Guia` y `Proveedor` heredan de `Persona`; `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural` heredan de `ServicioTuristico`. Hay composición en `Persona` → `Direccion` y en `Tour` → `Guia`.

## Cambios respecto a la Semana 5

- Se agregó la clase `ServicioTuristico` (nombre y duración en horas) y sus tres subclases: `RutaGastronomica` (número de paradas), `PaseoLacustre` (tipo de embarcación) y `ExcursionCultural` (lugar histórico).
- Se agregó `GestorServicios` en el paquete `data`, que crea dos servicios de ejemplo de cada tipo.
- El menú tiene una nueva opción **11. Ver tipos de servicios**, que muestra esos servicios por consola.
- El código del menú se movió de `Main` a `MenuConsola`, y la impresión de resultados a `PantallaResultados`. `Main` queda como punto de entrada.

## Cómo ejecutar la clase Main

### Desde IntelliJ IDEA

1. Clonar el repositorio: `git clone https://github.com/DiegoPenaRomeroDuoc/llanquihue-tour.git`
2. Abrir la carpeta en IntelliJ IDEA (*File → Open*) con JDK 17 o superior.
3. Verificar que `resources` esté marcada como *Resources Root* (clic derecho → *Mark Directory as*).
4. Ejecutar `src/ui/Main.java` (▶ *Run 'Main.main()'*).
5. Usar el menú escribiendo el número de la opción y presionando Enter.

### Desde el .jar

Desde la carpeta del proyecto:

```bash
java -jar dist/LlanquihueTourApp.jar
```

## Autor

Diego Peña Romero
