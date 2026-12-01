package jfilechooserconfiguración;

import javax.swing.*;
import java.io.File;
import java.nio.file.Path;

public class MiJFileChooser {

    public static String seleccionarElemento() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar Elemento");
        chooser.setFileSelectionMode(JFileChooser.FILES_AND_DIRECTORIES);
        int resultado = chooser.showOpenDialog(null);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile().toPath().toString();
        }

        return "";
    }

    public static String seleccionarDestino() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar Destino");
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int resultado = chooser.showOpenDialog(null);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile().toPath().toString();
        }

        return "";
    }

    public static String seleccionarCarpeta() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Seleccionar Carpeta");
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int resultado = chooser.showOpenDialog(null);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            return chooser.getSelectedFile().toPath().toString();
        }

        return "";
    }

    public static void chooserUno(JFileChooser chooser) {
        int result = chooser.showOpenDialog(null); // Por defecto FILES ONLY.

        if (result == JFileChooser.APPROVE_OPTION) {
            File archivo = chooser.getSelectedFile(); // Seleccionar archivo.
            Path ruta = archivo.toPath();
            System.out.println(ruta);
            System.out.println(ruta.getFileName());
            System.out.println(ruta.getParent());
        }
    }

    public static void chooserDos(JFileChooser chooser) {
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            Path directorio = chooser.getSelectedFile().toPath();
            System.out.println(directorio);
            System.out.println(directorio.getParent());
            System.out.println(directorio.getFileName());
        }
    }

    public static void chooserTres(JFileChooser chooser) {
        chooser.setDialogTitle("Esto funciona?");
        chooser.setToolTipText("Y esto?"); // Sí AMBOS
        chooser.setMultiSelectionEnabled(true);
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File[] archivos = chooser.getSelectedFiles();
            for (File archivo: archivos) {
                Path ruta = archivo.toPath();
                System.out.println(ruta);
            }
        }
    }
}
