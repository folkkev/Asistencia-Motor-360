
package co.edu.udistrital.controlador;

import co.edu.udistrital.vista.VentanaPrincipal;

public class ControladorPrincipal {

    private ControlladorModelo controlador;
    private ControladorVista controladorVista;
    private VentanaPrincipal ventana;

    public ControladorPrincipal() {
        controlador = new ControlladorModelo();
        controlador.cargarDatosPrueba();
        controladorVista = new ControladorVista(controlador);
        ventana = new VentanaPrincipal(controladorVista);
        ventana.setVisible(true);
    }
}
