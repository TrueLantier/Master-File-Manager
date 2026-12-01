package menú;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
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
        List<String> nombres = new ArrayList<>();
        String nombre = "1";
        while (!nombre.isEmpty()) {
            nombre = scanner.nextLine();
            nombres.add(nombre);
        }
        return nombres.toArray(new String[0]);
    }

    abstract void mostrarMenú();
}
