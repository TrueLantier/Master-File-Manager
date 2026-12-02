package menú;

import jfilechooserconfiguración.MiJFileChooser;
import nio.eliminar.NioEliminar;

public class MenúEliminar extends MenúGeneral{
    @Override
    public void iniciar() {
        ejecutarSubMenú = true;
        while (ejecutarSubMenú) {
            mostrarMenú();
            int opción = obtenerOpción();

            switch (opción) {

                case 1 -> {
                    String rutaDestino = MiJFileChooser.seleccionarElemento();
                    if (rutaDestino.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioEliminar.eliminarElemento(rutaDestino);
                    System.out.println("Operación Exitosa");
                }


                case 2 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    if (rutaDestino.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioEliminar.eliminarTodo(rutaDestino);
                    System.out.println("Operación Exitosa");
                }

                case 3 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String nombre = obtenerUnNombre();
                    if (rutaDestino.isEmpty() || nombre.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioEliminar.eliminarNombre(rutaDestino, nombre);
                    System.out.println("Operación Exitosa");

                }

                case 4 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    String[] nombres = obtenerNombres();
                    if (rutaDestino.isEmpty() || nombres.length < 1) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    NioEliminar.eliminarVariosNombres(rutaDestino, nombres);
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
                Opciones Eliminar
                1. Eliminar elemento (carpeta o archivo)
                2. Eliminar contenido
                3. Eliminar por nombre (no es case-sensitive)
                4. Eliminar por nombres
                
                0. Salir
                """);
    }
}
