package nio.duplicados;

import nio.Operaciones;
import nio.manejoerrores.MensajesError;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;

public class CalcularHash {
    private static Map<String, List<Path>> mapaHash;

    public static void hacerMapaHash(List<Map.Entry<Long, List<Path>>> listaDuplicadosTamaño) {
        mapaHash = new HashMap<>();

        for (Map.Entry<Long, List<Path>> grupoTamaño: listaDuplicadosTamaño) {
            for (Path candidato: grupoTamaño.getValue()) {
                try {
                    String hashHex = HexFormat.of().formatHex(sha256(candidato));
                    mapaHash.computeIfAbsent(hashHex, k -> new ArrayList<>()).add(candidato);
                } catch (Exception e) {
                    MensajesError.agregarError(candidato.toString(), Operaciones.BUSCAR_DUPLICADOS,
                            e.getMessage(), e);
                }
            }
        }
    }

    public static void mostrarMapaHash() {
        for (Map.Entry<String, List<Path>> entrada : mapaHash.entrySet()) {
            if (entrada.getValue().size() < 2) continue;
            List<Path> paths = entrada.getValue();
            String hashHex = entrada.getKey();

            System.out.println("Hash: " + hashHex.substring(0, 16));
            for (Path p : paths) {
                System.out.println("    " + p);
            }
            System.out.println();
        }
    }

    private static byte[] sha256(Path archivo) {
        MessageDigest md;
        try {
            md = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            MensajesError.agregarError(archivo.toString(), Operaciones.BUSCAR_DUPLICADOS,
                    "SHA-256 no disponible.", e);
            return new byte[0]; // PROCESAR BIEN
            //throw new IllegalStateException();
        }

        byte[] buffer = new byte[64 * 1024]; // 64 KB por lectura
        try (InputStream entrada = Files.newInputStream(archivo)){
            int leídos;
            while ((leídos = entrada.read(buffer)) != -1) {
                md.update(buffer, 0, leídos);
            }
        } catch (IOException e) {
            MensajesError.agregarError(archivo.toString(), Operaciones.BUSCAR_DUPLICADOS,
                    "Error en en el buffer de lectura.", e);
            return new byte[0];
        }

        return md.digest();
    }
}
