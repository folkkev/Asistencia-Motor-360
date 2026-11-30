package co.edu.udistrital.modelo;

import java.time.LocalDateTime;

public class MaletinRepuesto {

    private int codigoMaletin;
    private UnidadMovil unidad;
    private Tecnico tecnico;
    private Auditoria auditoria;
    private int idSolicitud;
    private LocalDateTime fechaRegistro;
    private final String categoriaRegistrada;
    private final String nombreTecnicoRegistrado;

    public enum Auditoria {
        EN_AUDITORIA,
        REVISADO,
        DESCARTADO,
        EN_SERVICIO
    }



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

    public int getCodigoMaletin() {
        return codigoMaletin;
    }

    public void setCodigoMaletin(int codigoMaletin) {
        if (codigoMaletin > 0) {
            this.codigoMaletin = codigoMaletin;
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

    public String getCategoriaRegistrada() {
        return categoriaRegistrada;
    }

    public String getNombreTecnicoRegistrado() {
        return nombreTecnicoRegistrado;
    }

    public int getIdSolicitud() {
        return idSolicitud;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
}