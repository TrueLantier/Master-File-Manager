package nio.duplicados;

import java.util.ArrayList;
import java.util.List;

public class GrupoTamaño {
    private List<InformaciónArchivo> archivosMismoTamaño;

    public void agregarArchivo(InformaciónArchivo archivo) {
        archivosMismoTamaño.add(archivo);
    }

    public List<InformaciónArchivo> getGrupoDuplicado() {
        return new ArrayList<>(archivosMismoTamaño); // Copia defensiva.
    }
}
