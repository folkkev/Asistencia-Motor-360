
package co.edu.udistrital.modelo;

import java.util.UUID;

public class UnidadMovil {

    private final UUID uuid;
    private CategoriaUnidad categoria;
    private EstadoOperativo estadoOperativo;
    private NivelDisponibilidad nivelDisponibilidad;
    private String zona;

    public enum CategoriaUnidad {
        GRUA,
        MOTOCICLETA_RESPUESTA_RAPIDA,
        VEHICULO_UTILITARIO,
        COCHE_LIGERO
    }

    public enum EstadoOperativo {
        OPERANDO,
        EN_TALLER,
        MANTENIMIENTO,
        LISTA_PARA_DESPACHO
    }

    public enum NivelDisponibilidad {
        DISPONIBLE,
        ASIGNADA,
        NO_DISPONIBLE
    }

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

    public boolean puedeAsignarse() {
        return nivelDisponibilidad == NivelDisponibilidad.DISPONIBLE && (estadoOperativo == EstadoOperativo.OPERANDO || estadoOperativo == EstadoOperativo.LISTA_PARA_DESPACHO);
    }

    public boolean asignar() {
        if (!puedeAsignarse()) {
            return false;
        }

        nivelDisponibilidad = NivelDisponibilidad.ASIGNADA;
        return true;
    }

    public void liberar() {
        if (estadoOperativo == EstadoOperativo.EN_TALLER || estadoOperativo == EstadoOperativo.MANTENIMIENTO) {
            nivelDisponibilidad = NivelDisponibilidad.NO_DISPONIBLE;
        } else {
            nivelDisponibilidad = NivelDisponibilidad.DISPONIBLE;
        }
    }

    public void enviarAMantenimiento() {
        estadoOperativo = EstadoOperativo.MANTENIMIENTO;
        nivelDisponibilidad = NivelDisponibilidad.NO_DISPONIBLE;
    }

    public void enviarATaller() {
        estadoOperativo = EstadoOperativo.EN_TALLER;
        nivelDisponibilidad = NivelDisponibilidad.NO_DISPONIBLE;
    }

    public void cambiarEstadoOperativo(EstadoOperativo estadoOperativo) {
        if (estadoOperativo == null) {
            throw new IllegalArgumentException("El estado operativo no puede ser nulo");
        }

        this.estadoOperativo = estadoOperativo;

        if (estadoOperativo == EstadoOperativo.EN_TALLER || estadoOperativo == EstadoOperativo.MANTENIMIENTO) {
            nivelDisponibilidad = NivelDisponibilidad.NO_DISPONIBLE;
        } else if (nivelDisponibilidad != NivelDisponibilidad.ASIGNADA) {
            nivelDisponibilidad = NivelDisponibilidad.DISPONIBLE;
        }
    }

    public UUID getUuid() {
        return uuid;
    }

    public CategoriaUnidad getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaUnidad categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría no puede ser nula");
        }
        this.categoria = categoria;
    }

    public EstadoOperativo getEstadoOperativo() {
        return estadoOperativo;
    }

    public NivelDisponibilidad getNivelDisponibilidad() {
        return nivelDisponibilidad;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        if (zona == null || zona.isBlank()) {
            throw new IllegalArgumentException("La zona no puede estar vacía");
        }
        this.zona = zona;
    }
}
