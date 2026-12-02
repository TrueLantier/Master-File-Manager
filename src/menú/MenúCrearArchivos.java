package menú;

import jfilechooserconfiguración.MiJFileChooser;
import nio.crear.*;

public class MenúCrearArchivos extends MenúGeneral{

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
                    elegirTipo();
                    NioCrearArchivo.crearArchivo(rutaDestino);
                    System.out.println("Operación Exitosa");
                }


                case 2 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String nombre = obtenerUnNombre();
                    if (rutaDestino.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    elegirTipo();
                    NioCrearArchivo.crearArchivo(rutaDestino, nombre);
                    System.out.println("Operación Exitosa");
                }

                case 3 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    System.out.print("Ingrese la cantidad de archivos a crear: ");
                    int cantidad = obtenerOpción();

                    if (rutaDestino.isEmpty() || cantidad < 1) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    elegirTipo();
                    NioCrearArchivo.crearArchivo(rutaDestino, cantidad);
                    System.out.println("Operación Exitosa");

                }

                case 4 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    System.out.print("Ingrese la cantidad de archivos a crear: ");
                    int cantidad = obtenerOpción();
                    String nombre = obtenerUnNombre();

                    if (rutaDestino.isEmpty() || cantidad < 1) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    elegirTipo();
                    NioCrearArchivo.crearArchivo(rutaDestino, nombre, cantidad);
                    System.out.println("Operación Exitosa");
                }

                case 0 -> ejecutarSubMenú = false;

                default -> System.out.println("Opción no válida.");
            }
        }
    }

    @Override
    void mostrarMenú() {
        System.out.println();
        System.out.println("""
                Opciones Crear Archivo
                1. Crear 1 archivo (predeterminado)
                2. Crear 1 archivo con nombre
                3. Crear varios archivos predeterminados
                4. Crear varios archivos con nombre (el mismo)
              
                0. Salir
                """);
    }

    private void elegirTipo() {
        boolean elegir = true;
        while (elegir) {
            System.out.println("Seleccione el tipo de archivo a crear.");
            System.out.println("Disponibles: .txt, .md, .sh, .java, .py");
            System.out.println("""
                1: .txt
                2: .md
                3: .sh
                4: .java
                5: .py
                """);

            int opción = obtenerOpción();
            switch (opción) {
                case 1 -> {
                    NioCrearArchivo.setTipoArchivo(".txt");
                    elegir = false;
                }
                case 2 -> {
                    NioCrearArchivo.setTipoArchivo(".md");
                    elegir = false;
                }
                case 3 -> {
                    NioCrearArchivo.setTipoArchivo(".sh");
                    elegir = false;
                }
                case 4 -> {
                    NioCrearArchivo.setTipoArchivo(".java");
                    elegir = false;
                }
                case 5 -> {
                    NioCrearArchivo.setTipoArchivo(".py");
                    elegir = false;
                }
                default -> System.out.println("Opción no válida.");
            }
        }
        System.out.println("Tipo de archivo elegido: " + NioCrearArchivo.getTipoArchivo());
    }
}
