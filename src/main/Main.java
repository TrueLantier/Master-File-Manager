package main;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import menú.MenúPrincipal;
import nio.duplicados.AlgoritmoBúsqueda;
import nio.manejoerrores.MensajesError;
import javax.swing.*;


public class Main {
    static void main(String[] args) throws Exception {
        UIManager.setLookAndFeel(new FlatMacDarkLaf());
        String ruta1 = "/home/angel/Documentos/ESCUELA/FASE 2/Master File Manager/src/laboratorio/salados";
        String ruta2 = "/home/angel/Documentos/ESCUELA/FASE 2/Master File Manager/src/laboratorio/salados/22";
        String ruta3 = "/home/angel/Documentos/ESCUELA/FASE 2/Master File Manager/src/laboratorio";
        String ruta4 = "/home/angel/Documentos/ESCUELA/FASE 2/Master File Manager/src/laboratorio/salados/33";
        String ruta5 = "/home/angel/Documentos/Mangas/pruebas/NOVELAS";
        String ruta6 = "/home/angel/Documentos/Mangas/pruebas/NOVELAS/Battle Through the Heavens 1401-1500.pdf";
        String ruta7 = "/home/angel/Vídeos/PELÍCULAS/carpeta";
        String ruta8 = "/home/angel/Vídeos";

        String[] nombres = { "1", "2", "3"};

        // AlgoritmoBúsqueda.algoritmoBúsqueda(ruta7);
        //AlgoritmoBúsqueda.algoritmoBúsquedaNombre(ruta7);
        //AlgoritmoBúsqueda.mostrarMapaTamaño();
        // BuscarDuplicados.mostrarMapaNombre();
        //BuscarDuplicados.mostrarLista();

        MenúPrincipal menú = new MenúPrincipal();
        menú.iniciar();

        MensajesError.mostrarErrores();
    }
}
