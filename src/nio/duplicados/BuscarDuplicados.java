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
    private static List<Path> listaElementos;
    private static List<Map.Entry<Long, List<Path>>> listaDuplicadosTamaño;
    private static List<Map.Entry<Long, List<Path>>> listaDuplicadosNombre;
    private static Map<Long, List<Path>> mapa;

    public static void inicioBúsqueda(String rutaDirectorio) {
        if (Validador.validar(rutaDirectorio, Operaciones.BUSCAR_DUPLICADOS)) {
            return;
        }

        hacerLista(rutaDirectorio);
        hacerMapa(listaElementos);
        buscarDuplicadosTamaño();
    }

    public static void hacerLista(String rutaElementos) {
        /**
         * Otra opción.
         * List<Path> paths = Files.walk(Path.of(rutaElementos)).filter(Files::isRegularFile).toList();
         */
        listaElementos = new ArrayList<>();
        try (Stream<Path> stream = Files.walk(Path.of(rutaElementos))) {
            stream.filter(Files::isRegularFile)
                    .forEach(path -> {
                        try {
                            BuscarDuplicados.agregarElemento(path); // Capturo error específico.
                        } catch (Exception e) {
                            MensajesError.agregarError(path.toString(), Operaciones.BUSCAR_DUPLICADOS,
                                    e.getMessage(), e);
                        }
                    });
        } catch (Exception e) {
            // Error de recorrido (permisos en un subdirectorio, etc.)
            MensajesError.agregarError(rutaElementos, Operaciones.BUSCAR_DUPLICADOS,
                    e.getMessage(), e);
        }
    }

    private static void hacerMapa(List<Path> elementos) {
        mapa = new HashMap<>();

        for (Path path : elementos) {
            try {
                long tamano = Files.size(path);
                List<Path> lista = mapa.computeIfAbsent(tamano, k -> new ArrayList<>());
                lista.add(path);

            } catch (Exception e) {
                MensajesError.agregarError(path.toString(), Operaciones.BUSCAR_DUPLICADOS,
                        e.getMessage(), e);
            }
        }
    }

    private static void buscarDuplicadosTamaño() {
        listaDuplicadosTamaño = new ArrayList<>();
        for (Map.Entry<Long, List<Path>> entrada : mapa.entrySet()) {
            if (entrada.getValue().size() > 1) {
                listaDuplicadosTamaño.add(entrada);
            }
        }

        // 2) Ordenar por tamaño para que la salida sea estable y legible.
        listaDuplicadosTamaño.sort(Map.Entry.comparingByKey());
    }

    private static void buscarDuplicadosNombre() {

    }

    public static Map<Long, List<Path>> getListaPorTamaño() {
        return new HashMap<>(mapa);
    }

    public static void mostrarLista() {
        System.out.println(listaElementos);
        System.out.println(listaElementos.size());
    }

    public static void mostrarMapaTamaño() {
        // 1) Filtras y ordenas las entradas que te interesan
        List<Map.Entry<Long, List<Path>>> duplicados = new ArrayList<>();
        for (Map.Entry<Long, List<Path>> entrada : mapa.entrySet()) {
            if (entrada.getValue().size() > 1) {
                duplicados.add(entrada);
            }
        }

        // 2) Ordenas por tamaño para que la salida sea estable y legible
        duplicados.sort(Map.Entry.comparingByKey());

        // 3) Imprimes
        for (Map.Entry<Long, List<Path>> entrada : duplicados) {
            long tamano = entrada.getKey();          // Long → long (unboxing)
            List<Path> paths = entrada.getValue();

            System.out.printf("=== Tamaño: %d bytes (%s) — %d archivos ===%n",
                    tamano, humano(tamano), paths.size());
            for (Path p : paths) {
                System.out.println("    " + p);
            }
            System.out.println();
        }
    }

    private static void agregarElemento(Path path) {
        listaElementos.add(path);
    }

    private static String humano(long bytes) {
        if (bytes < 1024) return bytes + " B";
        String[] unidades = {"KB", "MB", "GB", "TB", "PB", "EB"};
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        double valor = bytes / Math.pow(1024, exp);
        return String.format("%.1f %s", valor, unidades[exp - 1]);
    }
}
