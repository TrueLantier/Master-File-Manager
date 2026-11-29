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
 * Hacer mapa de tamaños y mapa de nombres.
 */

public class AlgoritmoBúsqueda {
    private static List<Path> listaElementos;
    private static Map<Long, List<Path>> mapaTamaño;
    private static List<Map.Entry<Long, List<Path>>> listaDuplicadosTamaño;
    private static Map<String, List<Path>> mapaNombre;
    private static List<Map.Entry<String, List<Path>>> listaDuplicadosNombre;

    public static void algoritmoBúsqueda(String rutaDirectorio) {
        if (Validador.validar(rutaDirectorio, Operaciones.BUSCAR_DUPLICADOS)) {
            return;
        }

        hacerLista(rutaDirectorio);
        hacerMapaTamaño(listaElementos);
        buscarDuplicadosTamaño();

        CalcularHash.hacerMapaHash(listaDuplicadosTamaño);
        CalcularHash.mostrarMapaHash();
    }

    public static void algoritmoBúsquedaNombre(String rutaDirectorio) {
        if (Validador.validar(rutaDirectorio, Operaciones.BUSCAR_DUPLICADOS)) {
            return;
        }
        hacerLista(rutaDirectorio);
        hacerMapaNombre(listaElementos);
        buscarDuplicadosNombre();
        mostrarMapaNombre();
    }

    public static void algoritmoBúsquedaTamaño(String rutaDirectorio) {
        if (Validador.validar(rutaDirectorio, Operaciones.BUSCAR_DUPLICADOS)) {
            return;
        }
        hacerLista(rutaDirectorio);
        hacerMapaTamaño(listaElementos);
        buscarDuplicadosTamaño();
        mostrarMapaTamaño();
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
                            listaElementos.add(path); // Capturo error específico.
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

    private static void hacerMapaTamaño(List<Path> elementos) {
        mapaTamaño = new HashMap<>();

        for (Path path : elementos) {
            try {
                long tamano = Files.size(path);
                List<Path> lista = mapaTamaño.computeIfAbsent(tamano, k -> new ArrayList<>());
                lista.add(path);

            } catch (Exception e) {
                MensajesError.agregarError(path.toString(), Operaciones.BUSCAR_DUPLICADOS,
                        e.getMessage(), e);
            }
        }
    }

    private static void buscarDuplicadosTamaño() {
        listaDuplicadosTamaño = new ArrayList<>();
        for (Map.Entry<Long, List<Path>> entrada : mapaTamaño.entrySet()) {
            if (entrada.getValue().size() > 1) {
                listaDuplicadosTamaño.add(entrada);
            }
        }

        // 2) Ordenar por tamaño para que la salida sea estable y legible.
        listaDuplicadosTamaño.sort(Map.Entry.comparingByKey());
    }

    private static void hacerMapaNombre(List<Path> elementos) {
        mapaNombre = new HashMap<>();

        for (Path path : elementos) {
            try {
                String nombre = path.getFileName().toString();
                List<Path> lista = mapaNombre.computeIfAbsent(nombre, s -> new ArrayList<>());
                lista.add(path);

            } catch (Exception e) {
                MensajesError.agregarError(path.toString(), Operaciones.BUSCAR_DUPLICADOS,
                        e.getMessage(), e);
            }
        }
    }

    private static void buscarDuplicadosNombre() {
        listaDuplicadosNombre = new ArrayList<>();
        for (Map.Entry<String, List<Path>> entrada : mapaNombre.entrySet()) {
            if (entrada.getValue().size() > 1) {
                listaDuplicadosNombre.add(entrada);
            }
        }

        listaDuplicadosNombre.sort(Map.Entry.comparingByKey());
    }

    public static List<Map.Entry<Long, List<Path>>> getListaDuplicadosTamaño() {
        return new ArrayList<>(listaDuplicadosTamaño);
    }

    public static void mostrarLista() {
        System.out.println(listaElementos);
        System.out.println(listaElementos.size());
    }

    public static void mostrarMapaTamaño() {
        for (Map.Entry<Long, List<Path>> entrada : listaDuplicadosTamaño) {
            long tamaño = entrada.getKey();          // Long → long (unboxing)
            List<Path> paths = entrada.getValue();

            System.out.printf("=== Tamaño: %d bytes (%s) — %d archivos ===%n",
                    tamaño, humano(tamaño), paths.size());
            for (Path p : paths) {
                System.out.println("    " + p);
            }
            System.out.println();
        }
    }

    public static void mostrarMapaNombre() {
        for (Map.Entry<String, List<Path>> entrada : listaDuplicadosNombre) {
            String nombre = entrada.getKey();
            List<Path> paths = entrada.getValue();

            System.out.println("Nombre: " + nombre);
            for (Path p : paths) {
                System.out.println("    " + p);
            }
            System.out.println();
        }
    }

    public static String humano(long bytes) {
        if (bytes < 1024) return bytes + " B";
        String[] unidades = {"KB", "MB", "GB", "TB", "PB", "EB"};
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        double valor = bytes / Math.pow(1024, exp);
        return String.format("%.1f %s", valor, unidades[exp - 1]);
    }
}
