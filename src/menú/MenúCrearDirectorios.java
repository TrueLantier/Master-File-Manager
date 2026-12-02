package menú;

import jfilechooserconfiguración.MiJFileChooser;
import nio.crear.NioCrearCarpeta;

public class MenúCrearDirectorios extends MenúGeneral{

    @Override
    public void iniciar() {
        ejecutarSubMenú = true;
        while (ejecutarSubMenú) {
            mostrarMenú();
            int opción = obtenerOpción();

            switch (opción) {

                case 1 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    if (rutaDestino.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioCrearCarpeta.crearCarpeta(rutaDestino);
                    System.out.println("Operación Exitosa");
                }


                case 2 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String nombre = obtenerUnNombre();
                    if (rutaDestino.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioCrearCarpeta.crearCarpeta(rutaDestino, nombre);
                    System.out.println("Operación Exitosa");
                }

                case 3 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    System.out.print("Ingrese la cantidad de carpetas a crear: ");
                    int cantidad = obtenerOpción();

                    if (rutaDestino.isEmpty() || cantidad < 1) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }

                    NioCrearCarpeta.crearCarpeta(rutaDestino, cantidad);
                    System.out.println("Operación Exitosa");

                }

                case 4 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String nombre = obtenerUnNombre();
                    System.out.println("Ingrese la cantidad de carpetas a crear: ");
                    int cantidad = obtenerOpción();

                    if (rutaDestino.isEmpty() || nombre.isEmpty() ||cantidad < 1) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }

                    NioCrearCarpeta.crearCarpeta(rutaDestino, nombre, cantidad);
                    System.out.println("Operación Exitosa");
                }

                case 5 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String[] nombres = obtenerNombres();

                    if (rutaDestino.isEmpty() || nombres.length < 1) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }

                    NioCrearCarpeta.crearCarpeta(rutaDestino, nombres, true);
                    System.out.println("Operación Exitosa");
                }

                case 6 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String[] nombres = obtenerNombres();

                    if (rutaDestino.isEmpty() || nombres.length < 1) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }

                    NioCrearCarpeta.crearCarpeta(rutaDestino, nombres, false);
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
                Opciones Crear Carpeta
                1. Crear 1 carpeta (predeterminada)
                2. Crear 1 carpeta con nombre
                3. Crear varias carpetas predeterminadas
                4. Crear varias carpetas con nombre (el mismo)
                5. Crear carpetas anidadas
                6. Crear carpetas no anidadas.
              
                0. Salir
                """);
    }
}
