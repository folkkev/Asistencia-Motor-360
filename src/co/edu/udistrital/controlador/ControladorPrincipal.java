
package co.edu.udistrital.controlador;

import co.edu.udistrital.vista.VentanaPrincipal;

/**
 * Inicializa los componentes MVC, carga los datos de prueba y muestra la ventana principal.
 */
public class ControladorPrincipal {

    private ControlladorModelo controlador;
    private ControladorVista controladorVista;
    private VentanaPrincipal ventana;

    /**
     * Crea el controlador del modelo, carga los datos de prueba, conecta el controlador de vista y muestra la ventana.
     */
    public ControladorPrincipal() {
        controlador = new ControlladorModelo();
        controlador.cargarDatosPrueba();
        controladorVista = new ControladorVista(controlador);
        ventana = new VentanaPrincipal(controladorVista);
        ventana.setVisible(true);
    }
}
