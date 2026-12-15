# Clínica Huellas

Aplicación de escritorio en JavaFX para gestionar las mascotas que atiende una clínica veterinaria: alta, búsqueda, baja, ficha con historial de visitas, registro de visitas y resumen económico.

Examen de Desarrollo de Interfaces (2º DAM). Alumno: **Rodrigo Franco**.

## Requisitos

- JDK 21 o superior
- Maven 3.8 o superior (o el wrapper incluido `mvnw`)

## Cómo ejecutarla

Desde la raíz del proyecto:

```bash
mvn clean javafx:run
```

También puedes ejecutar la clase `Launcher` desde el IDE. Si lo haces así, asegúrate de que el JDK del proyecto sea el 21.

## Funcionamiento

La aplicación tiene tres ventanas:

- **Principal**: listado de mascotas con búsqueda por nombre y filtro por especie, botones para dar de alta, ver la ficha y dar de baja una mascota, y un resumen con el número de mascotas por especie y el total facturado.
- **Alta de mascota**: formulario modal con nombre, especie, fecha de nacimiento, dueño y teléfono. Nombre, especie y dueño son obligatorios, y el teléfono solo admite números.
- **Ficha de mascota**: datos de la mascota, número de visitas, coste total, historial de visitas y formulario para registrar una visita nueva (fecha, motivo e importe).

## Datos

Los datos no se guardan. Al arrancar, la aplicación carga siete mascotas de ejemplo de tres especies (perro, gato y conejo), algunas con visitas. Todo lo que añadas o cambies se pierde al cerrar la aplicación.

## Estructura del proyecto

```
src/main/java/org/example/exameninterfacest1rodrigofrancofi/
├── HelloApplication.java      Arranque, carga de vistas y ventanas modales
├── Launcher.java              Clase principal para ejecutar la aplicación
├── controllers/               Controladores de las tres ventanas
├── data/ClinicaRepository.java  Datos en memoria y operaciones sobre ellos
└── models/                    Mascota y Visita

src/main/resources/
├── estilos.css                Estilos comunes (manual de estilo)
├── logo_app_mascotas_veterinaria.png
└── org/example/exameninterfacest1rodrigofrancofi/view/   Vistas FXML
```

## Manual de estilo

- Colores principales: verde `#2E7D6B` (cabeceras y botones principales) y naranja `#F28C28` (acciones destacadas y elementos seleccionados).
- Títulos en negrita de 22 pt, subtítulos de 16 pt y texto de 14 pt.
- El logo y el nombre del alumno aparecen en la cabecera de las tres ventanas.