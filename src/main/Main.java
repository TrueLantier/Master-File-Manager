package main;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import menú.MenúPrincipal;
import nio.manejoerrores.MensajesError;
import javax.swing.*;

public class Main {
    static void main(String[] args) throws Exception {
        // UIManager.setLookAndFeel(new FlatMacDarkLaf()); // Opcional
        MenúPrincipal menú = new MenúPrincipal();
        menú.iniciar();
        MensajesError.mostrarErrores();
    }
}
