
package co.edu.udistrital.modelo;

/**
 * Representa al personal técnico, su especialidad, sector y estado administrativo. Distingue la disponibilidad de la ocupación en un servicio activo.
 */
public class Tecnico {

    private String idTecnico;
    private String nombre;
    private Especialidad especialidad;
    private String situacionActual;
    private String sectorPatrullaje;
    private EstadoVigente estadoVigente;
    private boolean disponible;
    private boolean enServicio;

    /**
     * Áreas de especialización del técnico.
     */
    public enum Especialidad {
        /**
         * Mecánica general.
         */
        MECANICA_GENERAL,
        /**
         * Electricidad automotriz.
         */
        ELECTRICIDAD_AUTOMOTRIZ,
        /**
         * Neumáticos y frenos.
         */
        NEUMATICOS_Y_FRENOS,
        /**
         * Rescate pesado.
         */
        RESCATE_PESADO,
        /**
         * Cerrajería vehicular.
         */
        CERRAJERIA_VEHICULAR
    }

    /**
     * Estado administrativo del técnico, independiente de si atiende un servicio.
     */
    public enum EstadoVigente {
        /**
         * Técnico activo.
         */
        ACTIVO,
        /**
         * Técnico inactivo.
         */
        INACTIVO
    }

    /**
     * Crea un técnico y establece su disponibilidad inicial según su estado administrativo.
     * @param idTecnico identificador del técnico.
     * @param nombre nombre que se desea registrar.
     * @param especialidad especialidad del técnico.
     * @param situacionActual descripción de la situación actual.
     * @param sectorPatrullaje sector de patrullaje.
     * @param estadoVigente estado administrativo del técnico.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public Tecnico(String idTecnico, String nombre, Especialidad especialidad, String situacionActual, String sectorPatrullaje, EstadoVigente estadoVigente) {
        if (idTecnico == null || idTecnico.isBlank() || nombre == null || nombre.isBlank() || especialidad == null || estadoVigente == null) {
            throw new IllegalArgumentException("Datos del técnico inválidos");
        }

        this.idTecnico = idTecnico;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.situacionActual = situacionActual;
        this.sectorPatrullaje = sectorPatrullaje;
        this.estadoVigente = estadoVigente;
        this.disponible = (estadoVigente == EstadoVigente.ACTIVO);
    }

    /**
     * Consulta identificador del técnico.
     * @return identificador del técnico.
     */
    public String getIdTecnico() {
        return idTecnico;
    }

    /**
     * Actualiza identificador del técnico. Conserva el valor anterior si el nuevo dato es inválido.
     * @param idTecnico identificador del técnico.
     */
    public void setIdTecnico(String idTecnico) {
        if (idTecnico != null && !idTecnico.isBlank()) {
            this.idTecnico = idTecnico;
        }
    }

    /**
     * Consulta nombre.
     * @return nombre.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Actualiza nombre. Conserva el valor anterior si el nuevo dato es inválido.
     * @param nombre nombre que se desea registrar.
     */
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre;
        }
    }

    /**
     * Consulta especialidad técnica.
     * @return especialidad técnica.
     */
    public Especialidad getEspecialidad() {
        return especialidad;
    }

    /**
     * Actualiza especialidad técnica. Conserva el valor anterior si el nuevo dato es inválido.
     * @param especialidad especialidad del técnico.
     */
    public void setEspecialidad(Especialidad especialidad) {
        if (especialidad != null) {
            this.especialidad = especialidad;
        }
    }

    /**
     * Consulta situación actual del técnico.
     * @return situación actual del técnico.
     */
    public String getSituacionActual() {
        return situacionActual;
    }

    /**
     * Actualiza situación actual del técnico.
     * @param situacionActual descripción de la situación actual.
     */
    public void setSituacionActual(String situacionActual) {
        this.situacionActual = situacionActual;
    }

    /**
     * Consulta sector de patrullaje.
     * @return sector de patrullaje.
     */
    public String getSectorPatrullaje() {
        return sectorPatrullaje;
    }

    /**
     * Actualiza sector de patrullaje.
     * @param sectorPatrullaje sector de patrullaje.
     */
    public void setSectorPatrullaje(String sectorPatrullaje) {
        this.sectorPatrullaje = sectorPatrullaje;
    }

    /**
     * Consulta estado administrativo.
     * @return estado administrativo.
     */
    public EstadoVigente getEstadoVigente() {
        return estadoVigente;
    }

    /**
     * Actualiza el estado administrativo si no es nulo y recalcula la disponibilidad sin liberar un servicio activo.
     * @param estadoVigente estado administrativo del técnico.
     */
    public void setEstadoVigente(EstadoVigente estadoVigente) {
        if (estadoVigente != null) {
            this.estadoVigente = estadoVigente;

            this.disponible = (estadoVigente == EstadoVigente.ACTIVO) && !enServicio;
        }
    }

    /**
     * Comprueba la disponibilidad y el estado administrativo del técnico.
     * @return {@code true} si está disponible y activo.
     */
    public boolean isDisponible() {
        return disponible && estadoVigente == EstadoVigente.ACTIVO;
    }

    /**
     * Consulta si el técnico está ocupado en un servicio.
     * @return {@code true} si tiene un servicio activo.
     */
    public boolean isEnServicio() {
        return enServicio;
    }

    /**
     * Marca al técnico como ocupado si está disponible.
     * @return {@code true} si se ocupa; {@code false} si no está disponible.
     */
    public boolean ocupar() {
        if (!isDisponible()) {
            return false;
        }

        this.disponible = false;
        this.enServicio = true;
        return true;
    }

    /**
     * Finaliza la ocupación y devuelve la disponibilidad si el técnico está activo.
     */
    public void liberar() {
        this.enServicio = false;
        if (estadoVigente == EstadoVigente.ACTIVO) {
            this.disponible = true;
        }
    }
}
