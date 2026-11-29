
package co.edu.udistrital;

import javax.swing.SwingUtilities;
import co.edu.udistrital.controlador.ControladorPrincipal;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ControladorPrincipal());
    }
}
