package nio.renombrar;

import nio.Operaciones;
import nio.manejoerrores.MensajesError;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProcesarCadenas {
    private static int num = 1;
    private static final Pattern PATRON = Pattern.compile(
            "(\\d+(?:\\.\\d+)?)(?:\\s*-\\s*(\\d+(?:\\.\\d+)?))?"
    );

    private static List<String> palabrasClave = new ArrayList<>(
            Arrays.asList("Final", "Extra", "Especial", "Epílogo", "Prólogo"));
    private static List<String> listaProblemas = new ArrayList<>();

    public static void agregarPalabrasClave(String[] matrizClave) {
        Collections.addAll(palabrasClave, matrizClave); // Más limpia y eficiente.
        // palabrasClave.addAll(Arrays.asList(matrizClave));
        // palabrasClave.addAll(List.of(matrizClave));
    }
    public static void agregarProblemas(String ... problemas) {
        Collections.addAll(listaProblemas, problemas);
    }

    public static String nombreNuevoSinCadena(Path fuente, String cadena) {
        String nombreOriginal = fuente.getFileName().toString();
        return nombreOriginal.replace(cadena, "");
    }

    public static String nombreNuevoConPrefijo(Path fuente, String prefijo) {
        String nombreOriginal = fuente.getFileName().toString();
        return prefijo + nombreOriginal;
    }

    public static String nombreNuevoConSufijo(Path fuente, String sufijo) {
        Partes partes = Partes.de(fuente);
        return partes.base() + sufijo + partes.extension();
    }

    public static String nombreNuevoConExtensión(Path fuente, String nuevoNombre) {
        return nuevoNombre + Partes.de(fuente).extension();
    }

    /**
     * Mangas
     */
    public static String construirNombreManga(Path elemento, boolean tieneProblema) {
        String nombreManga = elemento.getParent().getFileName().toString();
        String nombreElemento = Partes.de(elemento).base();
        if (tieneProblema) {
            nombreElemento = encontrarProblemas(nombreElemento);
        }
        Matcher matcher = PATRON.matcher(nombreElemento);
        String númeroUno;
        String númeroDos;
        String clave = encontrarPalabraClave(nombreElemento);

        if (matcher.find()) {
            númeroUno = matcher.group(1);
            númeroDos = matcher.group(2);

            if (matcher.find()) {
                MensajesError.agregarError(elemento.toString(), Operaciones.RENOMBRAR,
                        "Archivo con más de tres números", new IllegalArgumentException());
                return Partes.de(elemento).base();
            }

            if (númeroDos != null) {
                return clave + númeroUno + "-" + númeroDos + " " + nombreManga;
            } else {
                return clave + númeroUno + " - " + nombreManga;
            }
        }

        return clave + nombreManga + " (sin número) " + ++num;
    }

    private static String encontrarPalabraClave(String nombre) {
        StringBuilder palabra = new StringBuilder();
        for (String clave: palabrasClave) {
            Pattern patrón = Pattern.compile("(?<!\\p{L})" + Pattern.quote(clave) + "(?!\\p{L})",
                    Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
            Matcher matcher = patrón.matcher(nombre);
            if (matcher.find()) {
                palabra.append(clave).append(" ");
            }
        }
        return palabra.toString();
    }

    private static String encontrarProblemas(String nombre) {
        nombre = nombre.toLowerCase();
        for (String problema: listaProblemas) {
            Pattern patrón = Pattern.compile(Pattern.quote(problema),
                    Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
           /*
              Este patrón los busca EXACTO, no cuando estén dentro de otras cadenas.
              Pattern patrón = Pattern.compile("(?<!\\p{L})" + Pattern.quote(problema) + "(?!\\p{L})",
              Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
            */
            Matcher matcher = patrón.matcher(nombre);
            while (matcher.find()) {
                //System.out.println(matcher.group());
                nombre = nombre.replace(matcher.group(), "");
            }
        }
        return nombre;
    }
}
