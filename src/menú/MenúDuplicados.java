package menú;

import jfilechooserconfiguración.MiJFileChooser;
import nio.duplicados.AlgoritmoBúsqueda;

public class MenúDuplicados extends MenúGeneral{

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
                    AlgoritmoBúsqueda.algoritmoBúsqueda(rutaDestino);
                    System.out.println("Operación Exitosa");
                }


                case 2 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    if (rutaDestino.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    AlgoritmoBúsqueda.algoritmoBúsquedaNombre(rutaDestino);
                    System.out.println("Operación Exitosa");
                }

                case 3 -> {
                    String rutaDestino = MiJFileChooser.seleccionarDestino();
                    if (rutaDestino.isEmpty()) {
                        System.out.println("Error o campo vacío.");
                        continue;
                    }
                    AlgoritmoBúsqueda.algoritmoBúsquedaTamaño(rutaDestino);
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
                Opciones Buscar Duplicados
                1. Búsqueda completa (más precisa pero más lenta)
                2. Búsqueda por nombres (más rápida pero menos precisa)
                3. Búsqueda por tamaños (término medio)
              
                0. Salir
                """);
    }
}
