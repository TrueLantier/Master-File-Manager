package menú;

public class MenúCopiar extends MenúGeneral {

    @Override
    public void iniciar() {
        ejecutarSubMenú = true;
        while (true) {
            mostrarMenú();
            int opción = obtenerOpción();

            switch (opción) {

                case 1 -> {

                }


                case 2 -> new MenúMover().iniciar();

                case 3 -> new MenúCrearDirectorios().iniciar();

                case 4 -> new MenúCrearArchivos().iniciar();

                case 5 -> new MenúDuplicados().iniciar();

                case 6 -> new MenúRenombrar().iniciar();

                case 7 -> new MenúEliminar().iniciar();

                case 8 -> new MenúGuardarNombres().iniciar();

                case 0 -> {
                    ejecutando = false;
                    System.out.println("Has salido del JAVA FILE MANAGER ");
                }

                default -> System.out.println(
                        "Opción no válida."
                );
            }
        }
    }

    @Override
    void mostrarMenú() {
        System.out.println("""
                1. Copiar un elemento
                2. Copiar carpeta (entera)
                3. Copiar cantidad (Ejemplo: los 10 primeros)
                4. Copiar por nombres (solo los que contengan cierto nombre)
              
                0. Salir
                """);
    }
}
