package co.edu.udistrital.modelo;

import java.time.LocalDateTime;

public class MaletinRepuesto {

    private int codigoMaletin;
    private TipoMaletin tipoMaletin;
    private UnidadMovil unidad;
    private Tecnico tecnico;
    private Auditoria auditoria;
    private int idSolicitud;
    private LocalDateTime fechaRegistro;

    public enum Auditoria {
        EN_AUDITORIA,
        REVISADO,
        DESCARTADO
    }

    public enum TipoMaletin {
        FRENOS,
        LLANTAS,
        BATERIAS,
        ORDINARIO
    }

    public MaletinRepuesto(int codigoMaletin, TipoMaletin tipoMaletin, UnidadMovil unidad,
                           Tecnico tecnico, Auditoria auditoria, int idSolicitud) {
        if (codigoMaletin <= 0 || tipoMaletin == null || unidad == null || tecnico == null || auditoria == null) {
            throw new IllegalArgumentException("Datos del maletín de repuesto inválidos");
        }
        this.codigoMaletin = codigoMaletin;
        this.tipoMaletin = tipoMaletin;
        this.unidad = unidad;
        this.tecnico = tecnico;
        this.auditoria = auditoria;
        this.idSolicitud = idSolicitud;
        this.fechaRegistro = LocalDateTime.now();
    }

    public int getCodigoMaletin() {
        return codigoMaletin;
    }

    public void setCodigoMaletin(int codigoMaletin) {
        if (codigoMaletin > 0) {
            this.codigoMaletin = codigoMaletin;
        }
    }

    public TipoMaletin getTipoMaletin() {
        return tipoMaletin;
    }

    public void setTipoMaletin(TipoMaletin tipoMaletin) {
        if (tipoMaletin != null) {
            this.tipoMaletin = tipoMaletin;
        }
    }

    public UnidadMovil getUnidad() {
        return unidad;
    }

    public void setUnidad(UnidadMovil unidad) {
        if (unidad != null) {
            this.unidad = unidad;
        }
    }

    public Tecnico getTecnico() {
        return tecnico;
    }

    public void setTecnico(Tecnico tecnico) {
        if (tecnico != null) {
            this.tecnico = tecnico;
        }
    }

    public Auditoria getAuditoria() {
        return auditoria;
    }

    public void setAuditoria(Auditoria auditoria) {
        if (auditoria != null) {
            this.auditoria = auditoria;
        }
    }

    public int getIdSolicitud() {
        return idSolicitud;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
}