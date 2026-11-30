
package co.edu.udistrital.modelo;

/**
 * Representa a un cliente de asistencia vial con cédula, nombre, tipo y teléfono. El tipo aporta puntos al triage de sus solicitudes.
 */
public class Cliente {

    private int cc;
    private String nombre;
    private TipoCliente tipoCliente;
    private long telefono;

    /**
     * Categoría del cliente y aporte al puntaje de triage.
     */
    public enum TipoCliente {
        /**
         * Cliente particular (1 punto).
         */
        PARTICULAR(1),
        /**
         * Cliente de flota (2 puntos).
         */
        FLOTA(2),
        /**
         * Compañía aseguradora (3 puntos).
         */
        ASEGURADORA(3);

        private final int puntos;

        TipoCliente(int puntosBase) {
            this.puntos = puntosBase;
        }

        /**
         * Consulta puntaje de la constante para el triage.
         * @return puntaje de la constante para el triage.
         */
        public int getPuntos() {
            return puntos;
        }
    }

    /**
     * Crea un cliente con cédula y teléfono positivos, nombre no vacío y tipo no nulo.
     * @param cc cédula del cliente.
     * @param nombre nombre que se desea registrar.
     * @param tipoCliente categoría del cliente.
     * @param telefono número telefónico positivo.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public Cliente(int cc, String nombre, TipoCliente tipoCliente, long telefono) {
        if (cc <= 0 || nombre == null || nombre.isBlank() || tipoCliente == null || telefono <= 0) {
            throw new IllegalArgumentException("Datos del cliente inválidos");
        }

        this.cc = cc;
        this.nombre = nombre;
        this.tipoCliente = tipoCliente;
        this.telefono = telefono;
    }

    /**
     * Consulta cédula del cliente.
     * @return cédula del cliente.
     */
    public int getCc() {
        return cc;
    }

    /**
     * Actualiza cédula del cliente.
     * @param cc cédula del cliente.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public void setCc(int cc) {
        if (cc <= 0) {
            throw new IllegalArgumentException("La cédula debe ser válida");
        }
        this.cc = cc;
    }

    /**
     * Consulta nombre.
     * @return nombre.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Actualiza nombre.
     * @param nombre nombre que se desea registrar.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    /**
     * Consulta tipo de cliente.
     * @return tipo de cliente.
     */
    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    /**
     * Actualiza tipo de cliente.
     * @param tipoCliente categoría del cliente.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public void setTipoCliente(TipoCliente tipoCliente) {
        if (tipoCliente == null) {
            throw new IllegalArgumentException("El tipo de cliente no puede ser nulo");
        }
        this.tipoCliente = tipoCliente;
    }

    /**
     * Consulta teléfono.
     * @return teléfono.
     */
    public long getTelefono() {
        return telefono;
    }

    /**
     * Actualiza teléfono.
     * @param telefono número telefónico positivo.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public void setTelefono(long telefono) {
        if (telefono <= 0) {
            throw new IllegalArgumentException("El teléfono debe ser válido");
        }
        this.telefono = telefono;
    }
}
