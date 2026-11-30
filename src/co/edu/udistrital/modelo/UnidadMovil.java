
package co.edu.udistrital.modelo;

import java.util.UUID;

/**
 * Representa un recurso móvil identificado mediante UUID. Mantiene su categoría, zona, estado operativo y nivel de disponibilidad.
 */
public class UnidadMovil {

    private final UUID uuid;
    private CategoriaUnidad categoria;
    private EstadoOperativo estadoOperativo;
    private NivelDisponibilidad nivelDisponibilidad;
    private String zona;

    /**
     * Tipos de unidades móviles del inventario.
     */
    public enum CategoriaUnidad {
        /**
         * Grúa.
         */
        GRUA,
        /**
         * Motocicleta de respuesta rápida.
         */
        MOTOCICLETA_RESPUESTA_RAPIDA,
        /**
         * Vehículo utilitario.
         */
        VEHICULO_UTILITARIO,
        /**
         * Coche ligero.
         */
        COCHE_LIGERO
    }

    /**
     * Estados operativos de la unidad móvil.
     */
    public enum EstadoOperativo {
        /**
         * Unidad operando.
         */
        OPERANDO,
        /**
         * Unidad en taller.
         */
        EN_TALLER,
        /**
         * Unidad en mantenimiento.
         */
        MANTENIMIENTO,
        /**
         * Unidad lista para despacho.
         */
        LISTA_PARA_DESPACHO
    }

    /**
     * Disponibilidad de la unidad para una asignación.
     */
    public enum NivelDisponibilidad {
        /**
         * Unidad disponible.
         */
        DISPONIBLE,
        /**
         * Unidad asignada a una solicitud.
         */
        ASIGNADA,
        /**
         * Unidad no disponible.
         */
        NO_DISPONIBLE
    }

    /**
     * Crea una unidad con UUID aleatorio y calcula la disponibilidad inicial según el estado operativo.
     * @param categoria categoría de la unidad.
     * @param estadoOperativo estado operativo de la unidad.
     * @param zona zona de operación.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public UnidadMovil(CategoriaUnidad categoria, EstadoOperativo estadoOperativo, String zona) {
        if (categoria == null || estadoOperativo == null || zona == null || zona.isBlank()) {
            throw new IllegalArgumentException("Datos de la unidad móvil inválidos");
        }

        this.uuid = UUID.randomUUID();
        this.categoria = categoria;
        this.estadoOperativo = estadoOperativo;
        this.zona = zona;
        this.nivelDisponibilidad = determinarDisponibilidad(estadoOperativo);
    }

    private NivelDisponibilidad determinarDisponibilidad(EstadoOperativo estado) {
        if (estado == EstadoOperativo.EN_TALLER || estado == EstadoOperativo.MANTENIMIENTO) {
            return NivelDisponibilidad.NO_DISPONIBLE;
        }

        return NivelDisponibilidad.DISPONIBLE;
    }

    /**
     * Verifica la disponibilidad y que el estado operativo permita el despacho.
     * @return {@code true} si la unidad está disponible y operando o lista para despacho.
     */
    public boolean puedeAsignarse() {
        return nivelDisponibilidad == NivelDisponibilidad.DISPONIBLE && (estadoOperativo == EstadoOperativo.OPERANDO || estadoOperativo == EstadoOperativo.LISTA_PARA_DESPACHO);
    }

    /**
     * Marca la unidad como ASIGNADA si cumple las condiciones de despacho.
     * @return {@code true} si se asigna; {@code false} si no procede.
     */
    public boolean asignar() {
        if (!puedeAsignarse()) {
            return false;
        }

        nivelDisponibilidad = NivelDisponibilidad.ASIGNADA;
        return true;
    }

    /**
     * Actualiza la disponibilidad al liberar la unidad según su estado operativo.
     */
    public void liberar() {
        if (estadoOperativo == EstadoOperativo.EN_TALLER || estadoOperativo == EstadoOperativo.MANTENIMIENTO) {
            nivelDisponibilidad = NivelDisponibilidad.NO_DISPONIBLE;
        } else {
            nivelDisponibilidad = NivelDisponibilidad.DISPONIBLE;
        }
    }

    /**
     * Consulta UUID de la unidad.
     * @return UUID de la unidad.
     */
    public UUID getUuid() {
        return uuid;
    }

    /**
     * Consulta categoría de la unidad.
     * @return categoría de la unidad.
     */
    public CategoriaUnidad getCategoria() {
        return categoria;
    }

    /**
     * Actualiza categoría de la unidad.
     * @param categoria categoría de la unidad.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public void setCategoria(CategoriaUnidad categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría no puede ser nula");
        }
        this.categoria = categoria;
    }

    /**
     * Consulta estado operativo de la unidad.
     * @return estado operativo de la unidad.
     */
    public EstadoOperativo getEstadoOperativo() {
        return estadoOperativo;
    }

    /**
     * Consulta nivel de disponibilidad de la unidad.
     * @return nivel de disponibilidad de la unidad.
     */
    public NivelDisponibilidad getNivelDisponibilidad() {
        return nivelDisponibilidad;
    }

    /**
     * Consulta zona de operación.
     * @return zona de operación.
     */
    public String getZona() {
        return zona;
    }

    /**
     * Actualiza zona de operación.
     * @param zona zona de operación.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public void setZona(String zona) {
        if (zona == null || zona.isBlank()) {
            throw new IllegalArgumentException("La zona no puede estar vacía");
        }
        this.zona = zona;
    }

    /**
     * Cambia el estado operativo y recalcula la disponibilidad si la unidad no está asignada.
     * @param nuevoEstado nuevo estado operativo de la unidad.
     * @return {@code true} si se cambia; {@code false} si el estado es nulo o la unidad está asignada.
     */
    public boolean cambiarEstadoOperativo(EstadoOperativo nuevoEstado) {
        if (nuevoEstado == null || nivelDisponibilidad == NivelDisponibilidad.ASIGNADA) {
            return false;
        }
        estadoOperativo = nuevoEstado;
        nivelDisponibilidad = determinarDisponibilidad(nuevoEstado);
        return true;
    }

}
