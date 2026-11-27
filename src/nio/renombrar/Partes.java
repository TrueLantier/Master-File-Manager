package nio.renombrar;

import java.nio.file.Files;
import java.nio.file.Path;

public record Partes(String base, String extension) {
    static Partes de(Path path) {
        String nombre = path.getFileName().toString();
        if (Files.isDirectory(path)) {
            return new Partes(nombre, "");
        }

        int i = nombre.lastIndexOf('.');
        if (i > 0) {
            String ext = nombre.substring(i + 1);
            // ".cbz" y ".7z" sí; ".5" no (solo dígitos)
            if (ext.matches("[A-Za-z0-9]{1,5}") && !ext.matches("\\d+"))
                return new Partes(nombre.substring(0, i), "." + ext);
        }
        return new Partes(nombre, "");
    }
}
