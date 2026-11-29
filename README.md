# Sistema de Contenido Audiovisual - Unidad 4 (POO)

Proyecto de la Unidad 4 de Programación Orientada a Objetos enfocado en mejorar el sistema de contenido audiovisual mediante código limpio, refactorización, principios SOLID, arquitectura MVC, persistencia de datos en CSV y pruebas unitarias con JUnit 5.

## Cambios y mejoras realizados

- **Persistencia en CSV:** Se implementó la lectura y escritura de datos en `data/contenidos.csv` para `Pelicula`, `SerieTV` y `Documental` (junto con `Actor`, `Temporada` e `Investigador`). `SerializadorCsv` se encarga de convertir los objetos a líneas CSV y viceversa, mientras que `RepositorioContenidoCSV` gestiona el archivo y controla escenarios de error como archivos faltantes, vacíos o líneas mal formadas.
- **Código limpio y refactorización:** Se mejoraron los nombres de clases, métodos y variables, se dividieron métodos extensos en partes más pequeñas y puntuales, se eliminó lógica duplicada y se incorporaron validaciones para evitar datos inválidos.
- **Principios SOLID:** Se separaron responsabilidades por clase (SRP), se dejó el sistema abierto a extensión sin alterar lo ya implementado (OCP), se mantuvo la sustitución con `ContenidoAudiovisual`, se crearon interfaces pequeñas y específicas como `RepositorioContenido` y `FormateadorContenido` (ISP) y se aplicó inyección de dependencias en el controlador (DIP).
- **Arquitectura MVC:** El proyecto quedó dividido entre el modelo (`src/modelo`), la vista por consola (`src/vista/ConsolaVista.java`) y el controlador (`src/controlador/ContenidoController.java` y `src/controlador/Main.java`).
- **Pruebas unitarias con JUnit 5:** En `test/modelo` (`EntidadesTest`, `SerializadorCsvTest` y `RepositorioContenidoCSVTest`) se añadieron pruebas para verificar casos normales, valores límite y manejo de excepciones.

## Cómo clonar y ejecutar el proyecto

1. **Clonar el repositorio:**
   Abre una terminal en la carpeta donde quieras guardar el proyecto y ejecuta:
   ``bash
   git clone [https://github.com/martolagarto2021-sudo/contenido-audiovisual-poo-u4.git](https://github.com/martolagarto2021-sudo/contenido-audiovisual-poo-u4.git)
   cd contenido-audiovisual-poo-u4``
   
   El programa se ejecuta desde la clase `Main`, ubicada en **`src/controlador/Main.java`**. Ahí está el método `main` que prepara el repositorio CSV (`data/contenidos.csv`), la vista de consola y el controlador para arrancar el menú.

