package co.edu.udistrital.Controllador;

import co.edu.udistrital.Estructuras.*;

import co.edu.udistrital.Modelo.*;
import co.edu.udistrital.Modelo.UnidadMovil.*;
import co.edu.udistrital.Modelo.SolicitudAsistencia.*;
import co.edu.udistrital.Modelo.Tecnico.*;
import co.edu.udistrital.Modelo.Cliente.*;

public class Controllador {
	
	private ListaEnlazada<Cliente> clientes;
	private ListaEnlazada<Tecnico> tecnicos;
	private ListaEnlazada<SolicitudAsistencia> solicitudes;
	private ListaEnlazada <UnidadMovil> unidades;
	
	private Cola<SolicitudAsistencia> ordinaria;
	private Cola<SolicitudAsistencia> prioritaria;
	private Cola<SolicitudAsistencia> critica;
	private int siguienteIdSolicitud;
	
	public Controllador() {
        this.clientes = new ListaEnlazada<>();
        this.tecnicos = new ListaEnlazada<>();
        this.unidades = new ListaEnlazada<>();
        this.solicitudes = new ListaEnlazada<>();
        this.siguienteIdSolicitud = 1;

        this.ordinaria = new Cola<>();
        this.prioritaria = new Cola<>();
        this.critica = new Cola<>();
    }


	public Cliente registrarCliente(int cc, String nombre,TipoCliente tipoCliente, int telefono) {
    if (nombre == null || nombre.isBlank()|| tipoCliente == null) {
        return null;
    }
    Cliente nuevo = new Cliente(cc, nombre, tipoCliente, telefono);
    clientes.agregar(nuevo);
    return nuevo;
    }
	public Tecnico registrarTecnico(String idTecnico, String nombre, Especialidad especialidad,String situacionActual, String sectorPatrullaje,EstadoVigente estadoVigente) {
    if (idTecnico == null || idTecnico.isBlank()|| nombre == null || nombre.isBlank()|| especialidad == null || estadoVigente == null) {
        return null;
    }
    Tecnico nuevo = new Tecnico(idTecnico, nombre, especialidad,
            situacionActual, sectorPatrullaje, estadoVigente);
    tecnicos.agregar(nuevo);
    return nuevo;
    }
	public UnidadMovil registrarUnidadMovil(CategoriaUnidad categoria, EstadoOperativo estadoActual, String zonaOperacion,NivelDisponibilidad nivelDisponibilidad) {
   
		if (categoria == null || estadoActual == null || nivelDisponibilidad == null) {
			return null;
    }

    NivelDisponibilidad dispEfectiva = nivelDisponibilidad;
    if (estadoActual == EstadoOperativo.MANTENIMIENTO|| estadoActual == EstadoOperativo.EN_TALLER) {
        dispEfectiva = NivelDisponibilidad.NO_DISPONIBLE;
    }

    UnidadMovil nueva = new UnidadMovil(categoria, estadoActual,zonaOperacion, dispEfectiva);
    unidades.agregar(nueva);
    return nueva;
    }

	public SolicitudAsistencia crearSolicitud(Cliente cliente, String ubicacion,CongestionVial congestionVial,NivelRiesgo nivelRiesgo,GravedadAveria gravedadAveria) {
		if (cliente == null || ubicacion == null || ubicacion.isBlank()) {
        return null;
    }

    SolicitudAsistencia solicitud = new SolicitudAsistencia(
            siguienteIdSolicitud++,
            cliente,
            ubicacion,
            congestionVial,
            nivelRiesgo,
            gravedadAveria
    );
    solicitudes.agregar(solicitud);
    encolarPorPrioridad(solicitud);
    return solicitud;
    }	

	private void encolarPorPrioridad(SolicitudAsistencia solicitud) {
    if (solicitud == null) {
        return;
    }
    NivelPrioridad prioridad = solicitud.getNivelPrioridad();
    if (prioridad == NivelPrioridad.CRITICA) {
        critica.encolar(solicitud);
    } else if (prioridad == NivelPrioridad.PRIORITARIA) {
        prioritaria.encolar(solicitud);
    } else {
        ordinaria.encolar(solicitud);
    }
}
	
	
}
