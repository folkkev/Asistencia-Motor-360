
package co.edu.udistrital;

import javax.swing.SwingUtilities;
import co.edu.udistrital.controlador.ControladorPrincipal;

/**
 * Punto de entrada de Asistencia Motor 360. Inicia la aplicación Swing en el hilo de despacho de eventos.
 */
public class Main {

    /**
     * Programa la creación del controlador principal en el hilo de eventos de Swing.
     * @param args argumentos de la línea de comandos; no se utilizan.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ControladorPrincipal());
    }
}
