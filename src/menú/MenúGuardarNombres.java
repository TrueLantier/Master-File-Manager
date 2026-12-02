package menú;

import jfilechooserconfiguración.MiJFileChooser;
import nio.guardarnombres.NioGuardarNombres;

public class MenúGuardarNombres extends MenúGeneral{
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
                    NioGuardarNombres.guardarNombres(rutaDestino);
                    System.out.println("Operación Exitosa");
                }


                case 2 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String nombre = obtenerUnNombre();
                    if (rutaDestino.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioGuardarNombres.guardarNombres(rutaDestino, true, nombre);
                    System.out.println("Operación Exitosa");
                }

                case 3 -> {
                    String rutaCarpeta = MiJFileChooser.seleccionarCarpeta();
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    if (rutaDestino.isEmpty() || rutaCarpeta.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioGuardarNombres.guardarNombres(rutaCarpeta, rutaDestino);
                    System.out.println("Operación Exitosa");

                }

                case 4 -> {
                    String rutaCarpeta = MiJFileChooser.seleccionarCarpeta();
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String nombre = obtenerUnNombre();
                    if (rutaDestino.isEmpty() || rutaCarpeta.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioGuardarNombres.guardarNombres(rutaCarpeta, rutaDestino, true, nombre);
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
        System.out.println("Ruta por defecto: \"src/nio/guardarnombres/listas\"");
        System.out.println("""
                Opciones Guardar Nombres
                1. Guardar todos los nombres de los elementos de un directorio
                2. Guardar solo los nombres que contengan cierta palabra
                3. Guardar todo y elegir dónde se guardad
                4. Guardar solo ciertos nombres y elegir dónde se guarda
              
                0. Salir
                """);
    }
}
