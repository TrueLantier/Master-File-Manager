package nio.duplicados;

import java.util.ArrayList;
import java.util.List;

public class GrupoDuplicado {
    private List<InformaciónArchivo> archivos;

    public void agregarArchivo(InformaciónArchivo archivo) {
        archivos.add(archivo);
    }

    public List<InformaciónArchivo> getGrupoDuplicado() {
        return new ArrayList<>(archivos); // Copia defensiva.
    }
}
