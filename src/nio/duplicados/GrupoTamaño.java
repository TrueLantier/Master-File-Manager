package nio.duplicados;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GrupoTamaño {
    private final Long tamaño;
    private List<Path> archivosMismoTamaño;

    public GrupoTamaño(Long tamaño) {
        this.tamaño = tamaño;
        archivosMismoTamaño = new ArrayList<>();
    }

    public void agregarArchivo(Path archivo) {
        archivosMismoTamaño.add(archivo);
    }

    public List<Path> getGrupoDuplicado() {
        return new ArrayList<>(archivosMismoTamaño); // Copia defensiva.
    }

    public Long getTamaño() {
        return tamaño;
    }
}
