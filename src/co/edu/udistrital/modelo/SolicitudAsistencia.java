
package co.edu.udistrital.modelo;

import java.time.LocalDateTime;

/**
 * Representa una petición de asistencia vinculada a un cliente. Calcula el triage, controla las transiciones de estado y conserva las referencias a los recursos y al repuesto despachado.
 */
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

    /**
     * Estados del ciclo de atención de una solicitud.
     */
    public enum EstadoSolicitud {
        /**
         * Solicitud pendiente de asignación.
         */
        PENDIENTE,
        /**
         * Solicitud con recursos asignados y atención en curso.
         */
        ATENDIDA,
        /**
         * Solicitud finalizada.
         */
        SOLUCIONADA
    }

    /**
     * Nivel de congestión y aporte al triage.
     */
    public enum CongestionVial {
        /**
         * Congestión baja (1 punto).
         */
        BAJA(1),
        /**
         * Congestión media (3 puntos).
         */
        MEDIA(3),
        /**
         * Congestión alta (5 puntos).
         */
        ALTA(5);

        private final int puntos;

        CongestionVial(int puntos) {
            this.puntos = puntos;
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
     * Nivel de riesgo y aporte al triage.
     */
    public enum NivelRiesgo {
        /**
         * Riesgo bajo (1 punto).
         */
        BAJO(1),
        /**
         * Riesgo medio (3 puntos).
         */
        MEDIO(3),
        /**
         * Riesgo alto (5 puntos).
         */
        ALTO(5);

        private final int puntos;

        NivelRiesgo(int puntos) {
            this.puntos = puntos;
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
     * Gravedad de la avería y aporte al triage.
     */
    public enum GravedadAveria {
        /**
         * Avería leve (2 puntos).
         */
        LEVE(2),
        /**
         * Avería grave (5 puntos).
         */
        GRAVE(5);

        private final int puntos;

        GravedadAveria(int puntos) {
            this.puntos = puntos;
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
     * Clasificación resultante del puntaje de triage.
     */
    public enum NivelPrioridad {
        /**
         * Puntaje inferior a 9.
         */
        ORDINARIA,
        /**
         * Puntaje entre 9 y 13.
         */
        PRIORITARIA,
        /**
         * Puntaje de 14 o más.
         */
        CRITICA
    }

    /**
     * Crea una solicitud pendiente asociada a un cliente, valida sus datos y calcula el triage inicial.
     * @param idSolicitud identificador de la solicitud.
     * @param cliente cliente asociado a la solicitud.
     * @param ubicacion ubicación de la incidencia.
     * @param congestionVial nivel de congestión vial.
     * @param nivelRiesgo nivel de riesgo.
     * @param gravedadAveria gravedad de la avería.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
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

    /**
     * Suma los puntos del tipo de cliente, congestión vial, riesgo y gravedad. Clasifica como ordinaria con menos de 9 puntos, prioritaria entre 9 y 13 y crítica a partir de 14.
     */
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

    /**
     * Reserva el técnico y la unidad si están disponibles y crea el registro de maletín en servicio. La transición a ATENDIDA se realiza por separado.
     * @param unidad unidad móvil.
     * @param tecnico técnico encargado.
     * @param codigoMaletin código del maletín.
     * @return {@code true} si los recursos se reservan; {@code false} si no procede.
     */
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

    /**
     * Cambia una solicitud pendiente a ATENDIDA cuando ya tiene unidad, técnico y maletín asignados.
     * @return {@code true} si cambia de estado; {@code false} si no cumple las condiciones.
     */
    public boolean marcarAtendida() {
        if (estadoSolicitud != EstadoSolicitud.PENDIENTE || unidadAsignada == null || tecnicoAsignado == null
                || maletinAsignado == null) {
            return false;
        }

        estadoSolicitud = EstadoSolicitud.ATENDIDA;
        return true;
    }

    /**
     * Finaliza una solicitud atendida con un repuesto, libera unidad y técnico, cambia el maletín a EN_AUDITORIA y registra la fecha de solución.
     * @param repuesto repuesto que se despacha.
     * @return {@code true} si se finaliza; {@code false} si no procede.
     */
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

    /**
     * Consulta identificador de la solicitud.
     * @return identificador de la solicitud.
     */
    public int getIdSolicitud() {
        return idSolicitud;
    }

    /**
     * Consulta cliente asociado.
     * @return cliente asociado.
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * Consulta ubicación de la incidencia.
     * @return ubicación de la incidencia.
     */
    public String getUbicacion() {
        return ubicacion;
    }

    /**
     * Consulta la unidad vinculada al servicio.
     * @return unidad asignada o {@code null} si no se ha asignado.
     */
    public UnidadMovil getUnidadAsignada() {
        return unidadAsignada;
    }

    /**
     * Consulta el técnico vinculado al servicio.
     * @return técnico asignado o {@code null} si no se ha asignado.
     */
    public Tecnico getTecnicoAsignado() {
        return tecnicoAsignado;
    }

    /**
     * Consulta el registro de maletín asociado.
     * @return maletín asignado o {@code null} si no se ha asignado.
     */
    public MaletinRepuesto getMaletinAsignado() {
        return maletinAsignado;
    }

    /**
     * Consulta el repuesto utilizado para finalizar el servicio.
     * @return repuesto despachado o {@code null} si no se ha registrado.
     */
    public Repuesto getRepuestoDespachado() {
        return repuestoDespachado;
    }

    /**
     * Consulta estado de la solicitud.
     * @return estado de la solicitud.
     */
    public EstadoSolicitud getEstadoSolicitud() {
        return estadoSolicitud;
    }

    /**
     * Consulta nivel de congestión vial.
     * @return nivel de congestión vial.
     */
    public CongestionVial getCongestionVial() {
        return congestionVial;
    }

    /**
     * Consulta nivel de riesgo.
     * @return nivel de riesgo.
     */
    public NivelRiesgo getNivelRiesgo() {
        return nivelRiesgo;
    }

    /**
     * Consulta gravedad de la avería.
     * @return gravedad de la avería.
     */
    public GravedadAveria getGravedadAveria() {
        return gravedadAveria;
    }

    /**
     * Consulta clasificación de prioridad.
     * @return clasificación de prioridad.
     */
    public NivelPrioridad getNivelPrioridad() {
        return nivelPrioridad;
    }

    /**
     * Consulta puntaje calculado del triage.
     * @return puntaje calculado del triage.
     */
    public int getPuntajePrioridad() {
        return puntajePrioridad;
    }
    
    /**
     * Consulta la fecha y hora de finalización.
     * @return fecha de solución o {@code null} si no se ha finalizado.
     */
    public LocalDateTime getFechaSolucion() {
        return fechaSolucion;
    }

    /**
     * Reemplaza el cliente por uno no nulo y recalcula el triage.
     * @param cliente cliente asociado a la solicitud.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("La solicitud debe tener un cliente");
        }

        this.cliente = cliente;
        recalcularTriage();
    }

    /**
     * Actualiza ubicación de la incidencia.
     * @param ubicacion ubicación de la incidencia.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public void setUbicacion(String ubicacion) {
        if (ubicacion == null || ubicacion.isBlank()) {
            throw new IllegalArgumentException("La ubicación no puede estar vacía");
        }

        this.ubicacion = ubicacion;
    }

    /**
     * Actualiza la congestión vial y recalcula el triage.
     * @param congestionVial nivel de congestión vial.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public void setCongestionVial(CongestionVial congestionVial) {
        if (congestionVial == null) {
            throw new IllegalArgumentException("La congestión no puede ser nula");
        }

        this.congestionVial = congestionVial;
        recalcularTriage();
    }

    /**
     * Actualiza el riesgo y recalcula el triage.
     * @param nivelRiesgo nivel de riesgo.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public void setNivelRiesgo(NivelRiesgo nivelRiesgo) {
        if (nivelRiesgo == null) {
            throw new IllegalArgumentException("El nivel de riesgo no puede ser nulo");
        }

        this.nivelRiesgo = nivelRiesgo;
        recalcularTriage();
    }

    /**
     * Actualiza la gravedad y recalcula el triage.
     * @param gravedadAveria gravedad de la avería.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public void setGravedadAveria(GravedadAveria gravedadAveria) {
        if (gravedadAveria == null) {
            throw new IllegalArgumentException("La gravedad no puede ser nula");
        }

        this.gravedadAveria = gravedadAveria;
        recalcularTriage();
    }

    /**
     * Libera los recursos de una solicitud atendida, borra sus referencias de asignación y vuelve al estado PENDIENTE.
     * @return {@code true} si se revierte; {@code false} si no procede.
     */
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

    /**
     * Vuelve a reservar los recursos de una solicitud solucionada si están disponibles y el maletín sigue en auditoría. Limpia el repuesto y la fecha, restableciendo el estado ATENDIDA.
     * @return {@code true} si se revierte; {@code false} si no procede.
     */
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
