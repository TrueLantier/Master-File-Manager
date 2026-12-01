package menú;

import java.util.Scanner;

public abstract class MenúGeneral {
    protected boolean ejecutando = true;
    protected boolean ejecutarSubMenú;
    protected Scanner scanner = new Scanner(System.in);

    public abstract void iniciar();

    protected int obtenerOpción() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Introduce un número válido.");
            }
        }
    }

    abstract void mostrarMenú();
}
