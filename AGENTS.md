# AGENTS.md

Examen de Interfaces, clínica Huellas. JavaFX 21 + FXML, Java 21, Maven.
Paquete: `org.example.exameninterfacest1rodrigofrancofi`. Ejecutar: `mvn clean javafx:run`.

## Estructura
- `HelloApplication`: arranque, `cargarVista()`, `mostrarModal()`, `ALUMNO`, `logo()`.
- `controllers/`: `MainController`, `AltaMascotasController`, `FichaMascotaController`.
- `data/ClinicaRepository`: singleton (`getInstancia()`), datos en memoria.
- `models/`: `Mascota`, `Visita`.
- `view/*.fxml` y `estilos.css` en resources.

## Cómo escribir código
- Comentarios con `//` en español, una línea. Nada de Javadoc.
- Nombres de `fx:id` con prefijo: `txt`, `lbl`, `btn`, `cmb`, `dp`, `tabla`, `col`, `img`.
- Lo de `@FXML` se usa en `initialize()`, no en el constructor.
- Sin streams largos, `Optional` encadenados ni reflexión. Código de 2º DAM.
- Validación: revisar todos los campos, marcar con `campo-error`, mensaje en `lbl-error`.
- Teléfono y importes: acepta coma y punto.
- Datos siempre desde `ClinicaRepository`, nunca copiar la lista.

## Clases CSS que existen
`cabecera`, `titulo-app`, `subtitulo-cabecera`, `etiqueta-autor`, `subtitulo-seccion`, `tarjeta-resumen`, `lbl-error`, `btn-primario` (verde), `btn-destacado` (naranja), `btn-secundario`.

## Historias
H1 listado, H2 búsqueda, H3 baja con confirmación, H4 resumen, H5 alta modal, H6 ficha, H7 registrar visita, H8 totales en la ficha. Solo implementa la historia que te pida.

## No tocar sin avisar
`pom.xml`, `module-info.java`, `.idea/`, `target/`.

## Git
Un commit por historia, formato `H# Nombre`. Añade archivos concretos, nunca `git add .`. No hagas commit, push ni rebase: los hago yo.