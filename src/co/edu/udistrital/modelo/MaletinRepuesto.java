package co.edu.udistrital.modelo;

import java.time.LocalDateTime;

/**
 * Registro del uso de un maletín en una solicitud. Conserva su código físico, datos de los recursos al asignarse y estado de auditoría; el código puede reutilizarse en otro registro después de la revisión.
 */
public class MaletinRepuesto {

    private int codigoMaletin;
    private UnidadMovil unidad;
    private Tecnico tecnico;
    private Auditoria auditoria;
    private int idSolicitud;
    private LocalDateTime fechaRegistro;
    private final String categoriaRegistrada;
    private final String nombreTecnicoRegistrado;

    /**
     * Estados del registro de utilización y auditoría de un maletín.
     */
    public enum Auditoria {
        /**
         * Maletín pendiente de revisión.
         */
        EN_AUDITORIA,
        /**
         * Maletín revisado, cuyo código vuelve a estar disponible.
         */
        REVISADO,
        /**
         * Maletín descartado, cuyo código no vuelve al inventario disponible.
         */
        DESCARTADO,
        /**
         * Maletín asignado a un servicio.
         */
        EN_SERVICIO
    }



    /**
     * Crea un registro de maletín, captura la fecha y conserva los nombres originales de categoría de unidad y técnico.
     * @param codigoMaletin código del maletín.
     * @param unidad unidad móvil.
     * @param tecnico técnico encargado.
     * @param auditoria estado del registro de auditoría.
     * @param idSolicitud identificador de la solicitud.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public MaletinRepuesto(int codigoMaletin, UnidadMovil unidad, Tecnico tecnico, Auditoria auditoria, int idSolicitud) {
        if (codigoMaletin <= 0 || unidad == null || tecnico == null || auditoria == null) {
            throw new IllegalArgumentException("Datos del maletín de repuesto inválidos");
        }
        this.codigoMaletin = codigoMaletin;
        this.unidad = unidad;
        this.tecnico = tecnico;
        this.auditoria = auditoria;
        this.idSolicitud = idSolicitud;
        this.fechaRegistro = LocalDateTime.now();
        this.categoriaRegistrada = unidad.getCategoria().name();
        this.nombreTecnicoRegistrado = tecnico.getNombre();
    }

    /**
     * Consulta código físico del maletín.
     * @return código físico del maletín.
     */
    public int getCodigoMaletin() {
        return codigoMaletin;
    }

    /**
     * Actualiza código físico del maletín. Conserva el valor anterior si el nuevo dato es inválido.
     * @param codigoMaletin código del maletín.
     */
    public void setCodigoMaletin(int codigoMaletin) {
        if (codigoMaletin > 0) {
            this.codigoMaletin = codigoMaletin;
        }
    }


    /**
     * Consulta unidad asociada al registro.
     * @return unidad asociada al registro.
     */
    public UnidadMovil getUnidad() {
        return unidad;
    }

    /**
     * Actualiza unidad asociada al registro. Conserva el valor anterior si el nuevo dato es inválido.
     * @param unidad unidad móvil.
     */
    public void setUnidad(UnidadMovil unidad) {
        if (unidad != null) {
            this.unidad = unidad;
        }
    }

    /**
     * Consulta técnico asociado al registro.
     * @return técnico asociado al registro.
     */
    public Tecnico getTecnico() {
        return tecnico;
    }

    /**
     * Actualiza técnico asociado al registro. Conserva el valor anterior si el nuevo dato es inválido.
     * @param tecnico técnico encargado.
     */
    public void setTecnico(Tecnico tecnico) {
        if (tecnico != null) {
            this.tecnico = tecnico;
        }
    }

    /**
     * Consulta estado de auditoría.
     * @return estado de auditoría.
     */
    public Auditoria getAuditoria() {
        return auditoria;
    }

    /**
     * Actualiza estado de auditoría. Conserva el valor anterior si el nuevo dato es inválido.
     * @param auditoria estado del registro de auditoría.
     */
    public void setAuditoria(Auditoria auditoria) {
        if (auditoria != null) {
            this.auditoria = auditoria;
        }
    }

    /**
     * Consulta la categoría de la unidad capturada al crear el registro.
     * @return nombre de la categoría original.
     */
    public String getCategoriaRegistrada() {
        return categoriaRegistrada;
    }

    /**
     * Consulta el nombre del técnico capturado al crear el registro.
     * @return nombre original del técnico.
     */
    public String getNombreTecnicoRegistrado() {
        return nombreTecnicoRegistrado;
    }

    /**
     * Consulta identificador de la solicitud.
     * @return identificador de la solicitud.
     */
    public int getIdSolicitud() {
        return idSolicitud;
    }

    /**
     * Consulta el momento en que se creó el registro de maletín.
     * @return fecha y hora del registro.
     */
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
}