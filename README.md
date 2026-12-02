# Master File Manager

Herramienta de consola en Java para automatizar operaciones tediosas
con archivos y carpetas: renombrar cientos de archivos, encontrar
duplicados, crear estructuras de carpetas, etc.

## Características

| # | Operación            | Qué ofrece |
|---|----------------------|------------|
| 1 | Copiar               | Copiar varios elementos, se puede filtrar por un deeterminado nombre |
| 2 | Mover                | Mover archivos, directorios, se tiene manejo de excepciones |
| 3 | Crear carpetas       | Varias a la vez y con distintos nombres |
| 4 | Crear archivos       | Varios a la vez, hay varios tipos a elegir |
| 5 | Buscar duplicados    | Filtros por tamaño, comparación por SHA-256, hay posbilidad de solo buscar por nombres |
| 6 | Renombrar            | Masivo, prefijos/sufijos, quitar subcadenas, expresiones regulares |
| 7 | Eliminar             | Eliminar contenido selectivo por nombre |
| 8 | Guardar nombres      | Lista los nombres de un directorio y los guarda en un .txt |

## Destacados

### Renombrado masivo
Organizar mangas: Renombrar toda una carpeta llena de archivos extrayendo un 
patrón (como número de capítulo) y poniéndole a todos los elementos 
el nombre de la carpeta (nombre del manga). 

### Búsqueda de duplicados
El algoritmo primero agrupa por tamaños y luego descarta los elementos únicos.
Luego usa SHA-256 para hacer una comparación más precisa. 
La opción de búsqueda solo por nombres es más rápida y en ocasiones más útil.

## Requisitos

- JDK 25 o superior

## Instalación y ejecución

### Desde IntelliJ IDEA
1. Clona el repositorio: `git clone <URL-del-repo>`
2. Abre la carpeta del proyecto en IntelliJ (File > Open).
3. Verifica que el SDK del proyecto sea Java 25 (File > Project Structure > Project).
4. Ejecuta la clase `Main` (clic derecho > Run).

### Desde la terminal
```bash
git clone <URL-del-repo>
cd <carpeta-del-repo>
mkdir out
javac -d out $(find src -name "*.java")
java -cp out <paquete.Main>
```

## Uso
![Menú](src/laboratorio/salauno/menú.png)

![OpciónCopiar](src/laboratorio/salauno/copiar.png)

## Estructura del proyecto
- La lógica del proyecto se concentra en la carpeta nio, todos los menúes están en la carpeta menú
y para trabajar y experimentar se usa la carpeta laboratorio.
- La forma de elegir archivos y rutas para operar se hizo con
JFileChooser, hay una clase encargada de manejar los errores llamada 
MensajesError.java.
- El paquete llamado pruebas son clases que se usaron para comprender
conceptos a usar en el proyecto.

## Decisiones de diseño
Por qué consola y NIO.2
- Inicialmente se pensaba hacer con GUI usando Swing, pero esto demostró ser bastante complejo.
No obstante, la consola demostró ser mucho más útil en sencillez.
- En un principio se uso java.io para trabajar con archivos (consultar historial de commits),
sin embargo, el hecho de no tener excepciones hacía difícil identificar y corregir errores. Por ese se 
prefirió java.nio.

## Autor
Angel Eduardo Pedraza Ordoñez