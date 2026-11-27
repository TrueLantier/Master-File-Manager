package nio.duplicados;

import java.nio.file.Path;

public record InformaciónArchivo(Path path, Long tamaño, String nombre, String hash) {}
