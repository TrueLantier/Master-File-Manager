package menú;

public class MenúPrincipal extends MenúGeneral {

    @Override
    public void iniciar() {
        while (ejecutando) {
            mostrarMenú();
            int opción = obtenerOpción();

            switch (opción) {

                case 1 -> new MenúCopiar().iniciar();

                case 2 -> new MenúMover().iniciar();

                case 3 -> new MenúCrearDirectorios().iniciar();

                case 4 -> new MenúCrearArchivos().iniciar();

                case 5 -> new MenúDuplicados().iniciar();

                case 6 -> new MenúRenombrar().iniciar();

                case 7 -> new MenúEliminar().iniciar();

                case 8 -> new MenúGuardarNombres().iniciar();

                case 0 -> {
                    ejecutando = false;
                    System.out.println("\tHas salido del JAVA FILE MANAGER ");
                }

                default -> System.out.println(
                        "Opción no válida."
                );
            }
        }
    }

    @Override
    public void mostrarMenú() {
        System.out.println("""

                ===== JAVA FILE MANAGER =====

                1. Copiar
                2. Mover
                3. Crear carpetas
                4. Crear archivos
                5. Buscar duplicados
                6. Renombrar
                7. Eliminar
                8. Guardar nombres

                0. Salir
                """);
    }
}