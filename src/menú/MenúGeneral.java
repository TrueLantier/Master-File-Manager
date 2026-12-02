package menú;

import java.util.ArrayList;
import java.util.List;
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

    protected String[] obtenerNombres() {
        System.out.println("Escriba \"FMexit\" para dejar de escribir nombres.");
        List<String> nombres = new ArrayList<>();
        String nombre = "";
        while (!nombre.equals("FMexit")) {
            nombre = scanner.nextLine();
            nombres.add(nombre);
        }
        return nombres.toArray(new String[0]);
    }

    protected String obtenerUnNombre() {
        System.out.print("Escriba el nombre: ");
        return scanner.nextLine();
    }

    abstract void mostrarMenú();
}
