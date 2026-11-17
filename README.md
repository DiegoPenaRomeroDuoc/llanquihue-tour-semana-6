# LlanquihueTourApp

Actividad formativa Semana 4 — Desarrollo Orientado a Objetos I (Duoc UC)
**"Construyendo una lista de objetos desde archivo"** · Caso Llanquihue Tour

## Descripción

Llanquihue Tour es una agencia de turismo de la comuna de Llanquihue (Región de Los Lagos) que ofrece rutas gastronómicas, paseos lacustres, excursiones culturales y tours personalizados. Necesita gestionar sus tours clasificados por tipo para mostrarlos en catálogos según las preferencias de sus clientes.

El programa:

1. Lee el archivo `resources/tours.txt` línea por línea.
2. Separa cada línea con `split(";")`.
3. Crea un objeto `Tour` por cada línea y lo guarda en un `ArrayList<Tour>`.
4. Recorre la colección y muestra todos los tours.
5. Filtra los tours por **tipo** (`gastronomico`) y por **precio** (hasta $30.000), y busca un tour por **nombre**.

## Estructura de carpetas

```
LlanquihueTourApp/
├── resources/
│   └── tours.txt            # datos de los tours (separados por ;)
├── src/
│   ├── model/
│   │   ├── Tour.java        # clase que representa un tour (datos del archivo)
│   │   ├── Validador.java   # reglas de validación centralizadas (DRY)
│   │   ├── Persona.java     # clase base (Semana 3)
│   │   ├── Cliente.java     # hereda de Persona (Semana 3)
│   │   ├── Guia.java        # hereda de Persona (Semana 3)
│   │   └── Direccion.java   # composición: Persona tiene una Direccion (Semana 3)
│   ├── data/
│   │   └── GestorDatos.java # lee el archivo y crea el ArrayList de tours
│   └── ui/
│       └── Main.java        # recorrido, filtrado y búsqueda por consola
├── Sumativa1_LlanquihueTour_Bimestre2.iml
└── README.md
```

| Paquete | Responsabilidad |
|---|---|
| `model` | Clases del dominio. `Tour` tiene 5 atributos privados, constructor, getters, setters y `toString()`. `Validador` concentra las validaciones para no repetirlas. `Persona`, `Cliente`, `Guia` y `Direccion` vienen de la Semana 3 (herencia y composición). |
| `data` | Acceso a datos. `GestorDatos` lee `tours.txt` y devuelve un `ArrayList<Tour>`. |
| `ui` | Interacción con el usuario. `Main` muestra la colección completa y los resultados filtrados. |
| `resources` | Archivos externos. `tours.txt` contiene los datos de entrada. |

## Formato del archivo `tours.txt`

Cada línea representa un tour con 5 campos separados por punto y coma, sin espacios entre campos:

```
nombre;tipo;comuna;duracionHoras;precio
Ruta del Kuchen;gastronomico;Frutillar;4;25000
```

Tipos usados: `gastronomico`, `lacustre`, `cultural`, `personalizado`.

## Cambios respecto a la Semana 3

Este proyecto es la continuación de la Sumativa 1 (Semana 3).

- Se agregaron los paquetes `data`, `ui` y la carpeta `resources`.
- La clase `Main` pasó del paquete `app` al paquete `ui` y ahora trabaja con la colección de tours leída desde archivo.
- Se agregó la clase `Tour` y el archivo `tours.txt`.
- **Aplicando el feedback de la Semana 3 (principio DRY):** la validación de "texto vacío" estaba repetida en `Persona`, `Direccion`, `Cliente` y `Guia`. Ahora todas esas clases, y también `Tour`, usan los métodos de la clase `Validador`, así que una regla se cambia en un solo lugar.

- **Aplicando el feedback de la Semana 2:** cada `toString()` separa sus datos (`|` o saltos de línea) para que la salida no quede pegada, los precios se muestran con formato chileno (`$25.000`) y todas las clases validan sus datos.

## Validaciones y manejo de errores

- Los setters de `Tour` validan sus datos usando `Validador` (texto obligatorio y números mayores que 0). Así, si una regla cambia, se modifica en un solo lugar.
- `GestorDatos` omite, con un mensaje por consola, las líneas que tengan una cantidad incorrecta de campos, números inválidos o datos que no pasen las validaciones, sin detener el programa.
- Si el archivo no existe, se informa el error y el programa continúa con una lista vacía.

## Cómo ejecutar la clase Main

**Desde IntelliJ IDEA**

1. Clonar el repositorio: `git clone https://github.com/DiegoPenaRomeroDuoc/llanquihue-tour.git`
2. Abrir la carpeta del proyecto en IntelliJ IDEA (*File → Open*).
3. Si lo pide, configurar el JDK (versión 11 o superior) en *File → Project Structure → Project SDK*.
4. Abrir `src/ui/Main.java` y presionar ▶ *Run 'Main.main()'*.

> El archivo se lee con la ruta relativa `resources/tours.txt`, por eso el directorio de trabajo debe ser la carpeta raíz del proyecto (es el valor por defecto en IntelliJ).

**Desde la terminal** (ubicado en la carpeta raíz del proyecto)

```bash
javac -encoding UTF-8 -d out src/model/*.java src/data/*.java src/ui/*.java
java -cp out ui.Main
```

## Ejemplo de salida

```
===== LLANQUIHUE TOUR - CATÁLOGO DE TOURS =====
Tours cargados desde el archivo: 8

=== 1. TODOS LOS TOURS ===
Ruta del Kuchen | Tipo: gastronomico | Comuna: Frutillar | Duración: 4 h | Precio: $25.000
Navegacion Lago Llanquihue | Tipo: lacustre | Comuna: Llanquihue | Duración: 3 h | Precio: $35.000
...

=== 2. TOURS DE TIPO "GASTRONOMICO" ===
Ruta del Kuchen | Tipo: gastronomico | Comuna: Frutillar | Duración: 4 h | Precio: $25.000
Sabores de Puerto Varas | Tipo: gastronomico | Comuna: Puerto Varas | Duración: 5 h | Precio: $38.000
Cerveceria Artesanal del Sur | Tipo: gastronomico | Comuna: Llanquihue | Duración: 3 h | Precio: $22.000
Total: 3 tour(s)

=== 3. TOURS CON PRECIO HASTA $30.000 ===
...
Total: 5 tour(s)

=== 4. BÚSQUEDA POR NOMBRE: "Navegacion Lago Llanquihue" ===
Encontrado -> Navegacion Lago Llanquihue | Tipo: lacustre | Comuna: Llanquihue | Duración: 3 h | Precio: $35.000
```

## Autor

Diego Peña Romero — Desarrollo Orientado a Objetos I, Duoc UC
