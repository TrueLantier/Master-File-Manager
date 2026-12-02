package menú;

import jfilechooserconfiguración.MiJFileChooser;
import nio.renombrar.NioRenombrar;

public class MenúRenombrar extends MenúGeneral{

    @Override
    public void iniciar() {
        ejecutarSubMenú = true;
        while (ejecutarSubMenú) {
            mostrarMenú();
            int opción = obtenerOpción();

            switch (opción) {

                case 1 -> {
                    String rutaDestino = MiJFileChooser.seleccionarElemento();
                    String nombre = obtenerUnNombre();
                    if (rutaDestino.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioRenombrar.renombrarElemento(rutaDestino, nombre);
                    System.out.println("Operación Exitosa");
                }


                case 2 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    if (rutaDestino.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioRenombrar.renombrarMangas(rutaDestino);
                    System.out.println("Operación Exitosa");
                }

                case 3 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String[] palabras = obtenerNombres();
                    if (rutaDestino.isEmpty() || palabras.length < 1) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioRenombrar.renombrarMangas(rutaDestino, palabras);
                    System.out.println("Operación Exitosa");
                }

                case 4 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String[] problemas = obtenerNombres();
                    if (rutaDestino.isEmpty() || problemas.length < 1) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioRenombrar.renombrarMangas(rutaDestino, true, problemas);
                    System.out.println("Operación Exitosa");
                }

                case 5 -> {
                    String rutaDestino = MiJFileChooser.seleccionarElemento();
                    String nombre = obtenerUnNombre(); // Prefijo
                    if (rutaDestino.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioRenombrar.agregarPrefijo(rutaDestino, nombre);
                    System.out.println("Operación Exitosa");
                }

                case 6 -> {
                    String rutaDestino = MiJFileChooser.seleccionarElemento();
                    String nombre = obtenerUnNombre(); // Sufijo
                    if (rutaDestino.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioRenombrar.agregarSufijo(rutaDestino, nombre);
                    System.out.println("Operación Exitosa");
                }

                case 7 -> {
                    String rutaDestino = MiJFileChooser.seleccionarElemento();
                    String nombre = obtenerUnNombre(); // Quitar
                    if (rutaDestino.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioRenombrar.quitarCadena(rutaDestino, nombre);
                    System.out.println("Operación Exitosa");
                }

                case 8 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String nombre = obtenerUnNombre();
                    if (rutaDestino.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioRenombrar.agregarTodoPrefijo(rutaDestino, nombre);
                    System.out.println("Operación Exitosa");
                }

                case 9 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String nombre = obtenerUnNombre();
                    if (rutaDestino.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioRenombrar.agregarTodoSufijo(rutaDestino, nombre);
                    System.out.println("Operación Exitosa");
                }

                case 10 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String nombre = obtenerUnNombre();
                    if (rutaDestino.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioRenombrar.quitarTodoCadena(rutaDestino, nombre);
                    System.out.println("Operación Exitosa");
                }

                case 0 -> ejecutarSubMenú = false;

                default -> System.out.println(
                        "Opción no válida."
                );
            }
        }
    }

    @Override
    void mostrarMenú() {
        System.out.println();
        System.out.println("""
                Opciones Renombrar
                1. Renombrar 1 elemento
                2. Renombrar varios elementos con el nombre de la carpeta padre
                3. Renombrar varios elementos (mangas) con palabras clave (epílogo, extra, etc)
                4. Renombrar varios elementos con problemas
                5. Agregar prefijo a 1 elemento
                6. Agregar sufijo a 1 elemento
                7. Quitar subcadena a 1 elemento
                8. Agregar prefijo a todos los elementos
                9. Agregar sufijo a todos los elementos
                10. Quitar subcadena a todos los elementos
                              
                0. Salir
                """);
    }
}
