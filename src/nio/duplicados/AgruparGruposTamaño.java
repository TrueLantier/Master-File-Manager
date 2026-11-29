package nio.duplicados;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AgruparGruposTamaño {
    private static List<GrupoTamaño> grupos = new ArrayList<>();

    public static void agregarGrupo() {

    }

    public static void procesarMapa(List<Map.Entry<Long, List<Path>>> listaDuplicadosTamaño) {
        for (Map.Entry<Long, List<Path>> entrada: listaDuplicadosTamaño) {
            if (entrada.getValue().size() > 1) {
                listaDuplicadosTamaño.add(entrada);
            }

            GrupoTamaño grupoTamaño = new GrupoTamaño(entrada.getKey());
        }


    }
}
