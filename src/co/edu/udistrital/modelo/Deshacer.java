package co.edu.udistrital.modelo;

/**
 * Encapsula la descripción de una acción y la operación que permite revertirla. El controlador almacena estas acciones en una pila LIFO.
 */
public class Deshacer {
    /**
     * Contrato de una operación reversible, ejecutada al solicitar Deshacer.
     */
    public interface Reversion {
        /**
         * Ejecuta la lógica necesaria para revertir una acción.
         * @return {@code true} si se revierte; {@code false} si no procede.
         */
        boolean revertir();
    }

    private final String descripcion;
    private final Reversion reversion;

    /**
     * Asocia una descripción con la operación de reversión correspondiente.
     * @param descripcion descripción de la acción.
     * @param reversion operación que permite revertir la acción.
     */
    public Deshacer(String descripcion, Reversion reversion) {
        this.descripcion = descripcion;
        this.reversion = reversion;
    }

    /**
     * Consulta descripción de la acción.
     * @return descripción de la acción.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Ejecuta la operación de reversión asociada.
     * @return resultado booleano de la reversión.
     */
    public boolean deshacer() {
        return reversion.revertir();
    }

}
