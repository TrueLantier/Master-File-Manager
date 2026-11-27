package nio.duplicados;

import nio.Operaciones;
import nio.manejoerrores.MensajesError;
import nio.manejoerrores.Validador;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

/**
 * Buscar ARCHIVOS duplicados.
 */

public class BuscarDuplicados {
    private static List<Path> listaElementos = new ArrayList<>();
    private static Map<Long, List<Path>> listaPorTamaño;

    public static void hacerLista(String rutaElementos) {
        if (Validador.validar(rutaElementos, Operaciones.BUSCAR_DUPLICADOS)) {
            return;
        }

        try (Stream<Path> paths = Files.walk(Path.of(rutaElementos))){

        } catch (Exception e) {
            MensajesError.agregarError(rutaElementos, Operaciones.BUSCAR_DUPLICADOS, e.getMessage(), e);
        }
    }

    private static void hacerMapa(List<Path> elementos) {
        listaPorTamaño = new HashMap<>();

    }
}
