package menú;

import jfilechooserconfiguración.MiJFileChooser;
import nio.copiarmover.NioCopiar;

public class MenúCopiar extends MenúGeneral {

    @Override
    public void iniciar() {
        ejecutarSubMenú = true;
        while (ejecutarSubMenú) {
            mostrarMenú();
            int opción = obtenerOpción();

            switch (opción) {

                case 1 -> {
                    String rutaInicial = MiJFileChooser.seleccionarElemento();
                    String rutaDestino = MiJFileChooser.seleccionarDestino();

                    if (rutaInicial.isEmpty() || rutaDestino.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }

                    NioCopiar.copiarElemento(rutaInicial, rutaDestino);
                    System.out.println("Operación Exitosa");
                }


                case 2 -> {
                    String rutaInicial = MiJFileChooser.seleccionarCarpeta();
                    String rutaDestino = MiJFileChooser.seleccionarDestino();

                    if (rutaInicial.isEmpty() || rutaDestino.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }

                    NioCopiar.copiarTodo(rutaInicial, rutaDestino);
                    System.out.println("Operación Exitosa");
                }

                case 3 -> {
                    String rutaInicial = MiJFileChooser.seleccionarCarpeta();
                    String rutaDestino = MiJFileChooser.seleccionarDestino();

                    System.out.print("Ingrese la cantidad de elementos a copiar: ");
                    int cantidad = obtenerOpción();

                    if (rutaInicial.isEmpty() || rutaDestino.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }

                    NioCopiar.copiarContenido(rutaInicial, rutaDestino, cantidad);
                    System.out.println("Operación Exitosa");

                }

                case 4 -> {
                    String rutaInicial = MiJFileChooser.seleccionarCarpeta();
                    String rutaDestino = MiJFileChooser.seleccionarDestino();

                    System.out.println("Ingrese los nombres de los elementos a copiar: ");
                    String[] nombres = obtenerNombres();

                    if (rutaInicial.isEmpty() || rutaDestino.isEmpty() || nombres.length < 1) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }

                    NioCopiar.copiarNombres(rutaInicial, rutaDestino, nombres);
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
                Opciones COPIAR
                1. Copiar un elemento
                2. Copiar carpeta (entera)
                3. Copiar cantidad (Ejemplo: los 10 primeros)
                4. Copiar por nombres (solo los que contengan cierto nombre)
              
                0. Salir
                """);
    }
}
