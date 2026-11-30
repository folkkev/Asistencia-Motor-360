
package co.edu.udistrital.modelo;

import java.time.LocalDateTime;

public class SolicitudAsistencia {

    private int idSolicitud;
    private Cliente cliente;
    private String ubicacion;
    private UnidadMovil unidadAsignada;
    private Tecnico tecnicoAsignado;
    private MaletinRepuesto maletinAsignado;
    private Repuesto repuestoDespachado;
    private EstadoSolicitud estadoSolicitud;
    private CongestionVial congestionVial;
    private NivelRiesgo nivelRiesgo;
    private GravedadAveria gravedadAveria;
    private NivelPrioridad nivelPrioridad;
    private int puntajePrioridad;
    private LocalDateTime fechaSolucion;

    public enum EstadoSolicitud {
        PENDIENTE,
        ATENDIDA,
        SOLUCIONADA
    }

    public enum CongestionVial {
        BAJA(1),
        MEDIA(3),
        ALTA(5);

        private final int puntos;

        CongestionVial(int puntos) {
            this.puntos = puntos;
        }

        public int getPuntos() {
            return puntos;
        }
    }

    public enum NivelRiesgo {
        BAJO(1),
        MEDIO(3),
        ALTO(5);

        private final int puntos;

        NivelRiesgo(int puntos) {
            this.puntos = puntos;
        }

        public int getPuntos() {
            return puntos;
        }
    }

    public enum GravedadAveria {
        LEVE(2),
        GRAVE(5);

        private final int puntos;

        GravedadAveria(int puntos) {
            this.puntos = puntos;
        }

        public int getPuntos() {
            return puntos;
        }
    }

    public enum NivelPrioridad {
        ORDINARIA,
        PRIORITARIA,
        CRITICA
    }

    public SolicitudAsistencia(int idSolicitud, Cliente cliente, String ubicacion, CongestionVial congestionVial, NivelRiesgo nivelRiesgo, GravedadAveria gravedadAveria) {
        if (idSolicitud <= 0 || cliente == null || ubicacion == null || ubicacion.isBlank() || congestionVial == null || nivelRiesgo == null || gravedadAveria == null) {
            throw new IllegalArgumentException("Datos de la solicitud inválidos");
        }

        this.idSolicitud = idSolicitud;
        this.cliente = cliente;
        this.ubicacion = ubicacion;
        this.congestionVial = congestionVial;
        this.nivelRiesgo = nivelRiesgo;
        this.gravedadAveria = gravedadAveria;
        this.estadoSolicitud = EstadoSolicitud.PENDIENTE;
        this.unidadAsignada = null;
        this.tecnicoAsignado = null;

        recalcularTriage();
    }

    public void recalcularTriage() {
        puntajePrioridad = cliente.getTipoCliente().getPuntos() + congestionVial.getPuntos() + nivelRiesgo.getPuntos() + gravedadAveria.getPuntos();
        if (puntajePrioridad >= 14) {
            nivelPrioridad = NivelPrioridad.CRITICA;
        } else if (puntajePrioridad >= 9) {
            nivelPrioridad = NivelPrioridad.PRIORITARIA;
        } else {
            nivelPrioridad = NivelPrioridad.ORDINARIA;
        }
    }

    public boolean asignarRecursos(UnidadMovil unidad, Tecnico tecnico, int codigoMaletin) {
        if (estadoSolicitud != EstadoSolicitud.PENDIENTE || unidad == null || tecnico == null || unidadAsignada != null || tecnicoAsignado != null || maletinAsignado != null || codigoMaletin <= 0) {
            return false;
        }

        if (!unidad.puedeAsignarse() || !tecnico.isDisponible()) {
            return false;
        }

        if (!tecnico.ocupar()) {
            return false;
        }

        if (!unidad.asignar()) {
            tecnico.liberar();
            return false;
        }

        unidadAsignada = unidad;
        tecnicoAsignado = tecnico;
        maletinAsignado = new MaletinRepuesto(codigoMaletin, unidad, tecnico,
                MaletinRepuesto.Auditoria.EN_SERVICIO, idSolicitud);

        return true;
    }

    public boolean marcarAtendida() {
        if (estadoSolicitud != EstadoSolicitud.PENDIENTE || unidadAsignada == null || tecnicoAsignado == null
                || maletinAsignado == null) {
            return false;
        }

        estadoSolicitud = EstadoSolicitud.ATENDIDA;
        return true;
    }

    public boolean marcarSolucionada(Repuesto repuesto) {
        if (estadoSolicitud != EstadoSolicitud.ATENDIDA || unidadAsignada == null || tecnicoAsignado == null
                || maletinAsignado == null || maletinAsignado.getAuditoria() != MaletinRepuesto.Auditoria.EN_SERVICIO
                || repuesto == null || repuestoDespachado != null) {
            return false;
        }

        unidadAsignada.liberar();
        tecnicoAsignado.liberar();

        repuestoDespachado = repuesto;
        maletinAsignado.setAuditoria(MaletinRepuesto.Auditoria.EN_AUDITORIA);
        fechaSolucion = LocalDateTime.now();
        estadoSolicitud = EstadoSolicitud.SOLUCIONADA;

        return true;
    }

    public int getIdSolicitud() {
        return idSolicitud;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public UnidadMovil getUnidadAsignada() {
        return unidadAsignada;
    }

    public Tecnico getTecnicoAsignado() {
        return tecnicoAsignado;
    }

    public MaletinRepuesto getMaletinAsignado() {
        return maletinAsignado;
    }

    public Repuesto getRepuestoDespachado() {
        return repuestoDespachado;
    }

    public EstadoSolicitud getEstadoSolicitud() {
        return estadoSolicitud;
    }

    public CongestionVial getCongestionVial() {
        return congestionVial;
    }

    public NivelRiesgo getNivelRiesgo() {
        return nivelRiesgo;
    }

    public GravedadAveria getGravedadAveria() {
        return gravedadAveria;
    }

    public NivelPrioridad getNivelPrioridad() {
        return nivelPrioridad;
    }

    public int getPuntajePrioridad() {
        return puntajePrioridad;
    }
    
    public LocalDateTime getFechaSolucion() {
        return fechaSolucion;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("La solicitud debe tener un cliente");
        }

        this.cliente = cliente;
        recalcularTriage();
    }

    public void setUbicacion(String ubicacion) {
        if (ubicacion == null || ubicacion.isBlank()) {
            throw new IllegalArgumentException("La ubicación no puede estar vacía");
        }

        this.ubicacion = ubicacion;
    }

    public void setCongestionVial(CongestionVial congestionVial) {
        if (congestionVial == null) {
            throw new IllegalArgumentException("La congestión no puede ser nula");
        }

        this.congestionVial = congestionVial;
        recalcularTriage();
    }

    public void setNivelRiesgo(NivelRiesgo nivelRiesgo) {
        if (nivelRiesgo == null) {
            throw new IllegalArgumentException("El nivel de riesgo no puede ser nulo");
        }

        this.nivelRiesgo = nivelRiesgo;
        recalcularTriage();
    }

    public void setGravedadAveria(GravedadAveria gravedadAveria) {
        if (gravedadAveria == null) {
            throw new IllegalArgumentException("La gravedad no puede ser nula");
        }

        this.gravedadAveria = gravedadAveria;
        recalcularTriage();
    }

    public boolean revertirAsignacion() {
        if (estadoSolicitud != EstadoSolicitud.ATENDIDA || unidadAsignada == null || tecnicoAsignado == null) {
            return false;
        }
        unidadAsignada.liberar();
        tecnicoAsignado.liberar();
        unidadAsignada = null;
        tecnicoAsignado = null;
        maletinAsignado = null;
        estadoSolicitud = EstadoSolicitud.PENDIENTE;
        return true;
    }

    public boolean revertirSolucion() {
        if (estadoSolicitud != EstadoSolicitud.SOLUCIONADA || unidadAsignada == null || tecnicoAsignado == null
                || maletinAsignado == null || repuestoDespachado == null
                || maletinAsignado.getAuditoria() != MaletinRepuesto.Auditoria.EN_AUDITORIA
                || !unidadAsignada.puedeAsignarse() || !tecnicoAsignado.isDisponible()) {
            return false;
        }
        if (!tecnicoAsignado.ocupar()) {
            return false;
        }
        if (!unidadAsignada.asignar()) {
            tecnicoAsignado.liberar();
            return false;
        }
        repuestoDespachado = null;
        maletinAsignado.setAuditoria(MaletinRepuesto.Auditoria.EN_SERVICIO);
        fechaSolucion = null;
        estadoSolicitud = EstadoSolicitud.ATENDIDA;
        return true;
    }

}
