
package co.edu.udistrital.controlador;

import co.edu.udistrital.modelo.*;
import co.edu.udistrital.modelo.Cliente.*;
import co.edu.udistrital.modelo.SolicitudAsistencia.*;
import co.edu.udistrital.modelo.Tecnico.*;
import co.edu.udistrital.modelo.UnidadMovil.*;
import co.edu.udistrital.modelo.estructuras.*;

public class ControlladorModelo {

    private ListaEnlazada<Cliente> clientes;
    private ListaEnlazada<Tecnico> tecnicos;
    private ListaEnlazada<SolicitudAsistencia> solicitudes;
    private ListaEnlazada<UnidadMovil> unidades;

    private Cola<SolicitudAsistencia> ordinaria;
    private Cola<SolicitudAsistencia> prioritaria;
    private Cola<SolicitudAsistencia> critica;
    
    private Pila<MaletinRepuesto> pilaAuditoriaMaletines;
    private int siguienteCodigoMaletin;
    private final Pila<Integer> maletinesDisponibles = new Pila<>();
    private final Pila<Repuesto> pilaRepuestos = new Pila<>();
    private int siguienteCodigoRepuesto = 1;
    private final Pila<Deshacer> pilaUndo = new Pila<>();
    private int siguienteIdSolicitud;
    
    private final ListaEnlazada<MaletinRepuesto> maletinesAuditados = new ListaEnlazada<>();

    public ControlladorModelo() {
        clientes = new ListaEnlazada<>();
        tecnicos = new ListaEnlazada<>();
        solicitudes = new ListaEnlazada<>();
        unidades = new ListaEnlazada<>();
        
        pilaAuditoriaMaletines = new Pila<>();
        siguienteCodigoMaletin = 1;

        ordinaria = new Cola<>();
        prioritaria = new Cola<>();
        critica = new Cola<>();

        siguienteIdSolicitud = 1;
    }
    
    

	public void cargarDatosPrueba() {
	
	    Cliente cliente1 = registrarCliente(
	            1001001, "Ana Pérez",
	            TipoCliente.PARTICULAR, 6010001);
	
	    Cliente cliente2 = registrarCliente(
	            1001002, "Carlos López",
	            TipoCliente.FLOTA, 6010002);
	
	    Cliente cliente3 = registrarCliente(
	            1001003, "María Gómez",
	            TipoCliente.ASEGURADORA, 6010003);
	
	    registrarTecnico("TEC001", "Andrés Torres",
	            Especialidad.MECANICA_GENERAL,
	            "Disponible", "Norte", EstadoVigente.ACTIVO);
	
	    registrarTecnico("TEC002", "Laura García",
	            Especialidad.NEUMATICOS_Y_FRENOS,
	            "Disponible", "Sur", EstadoVigente.ACTIVO);
	
	    registrarUnidadMovil(CategoriaUnidad.GRUA,
	            EstadoOperativo.LISTA_PARA_DESPACHO, "Norte");
	
	    registrarUnidadMovil(CategoriaUnidad.VEHICULO_UTILITARIO,
	            EstadoOperativo.LISTA_PARA_DESPACHO, "Sur");
	
	    registrarUnidadMovil(CategoriaUnidad.COCHE_LIGERO,
	            EstadoOperativo.MANTENIMIENTO, "Centro");
	
	    crearSolicitud(cliente1, "Suba",
	            CongestionVial.BAJA, NivelRiesgo.BAJO,
	            GravedadAveria.LEVE);
	
	    crearSolicitud(cliente2, "Autopista Norte",
	            CongestionVial.ALTA, NivelRiesgo.ALTO,
	            GravedadAveria.GRAVE);
	
	    crearSolicitud(cliente3, "Kennedy",
	            CongestionVial.MEDIA, NivelRiesgo.MEDIO,
	            GravedadAveria.LEVE);
	
	    registrarMaletin();
	    registrarMaletin();
	    registrarMaletin();

	    prepararRepuesto("Batería");
	    prepararRepuesto("Llanta");
	    prepararRepuesto("Filtro de aceite");
	    
	    while (!pilaUndo.estaVacia()) {
	        pilaUndo.pop();
	    }
	}


    public Cliente registrarCliente(int cc, String nombre, TipoCliente tipoCliente, long telefono) {
        if (cc <= 0 || existeCliente(cc)) {
            return null;
        }

        try {
            Cliente nuevo = new Cliente(cc, nombre, tipoCliente, telefono);
            clientes.agregar(nuevo);
            registrarAccion("Registrar cliente " + cc, () -> clientes.eliminarElemento(nuevo));
            return nuevo;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public Tecnico registrarTecnico(String idTecnico, String nombre, Especialidad especialidad, String situacionActual,  String sectorPatrullaje,  EstadoVigente estadoVigente) {
        if (idTecnico == null || idTecnico.isBlank()
                || existeTecnico(idTecnico)) {
            return null;
        }

        try {
            Tecnico nuevo = new Tecnico( idTecnico, nombre, especialidad, situacionActual, sectorPatrullaje, estadoVigente);
            tecnicos.agregar(nuevo);
            registrarAccion("Registrar técnico " + idTecnico, () -> tecnicos.eliminarElemento(nuevo));
            return nuevo;

        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public UnidadMovil registrarUnidadMovil(CategoriaUnidad categoria,  EstadoOperativo estadoOperativo, String zonaOperacion) {
        if (categoria == null || estadoOperativo == null || zonaOperacion == null || zonaOperacion.isBlank()) {
            return null;
        }

        UnidadMovil nueva = new UnidadMovil( categoria, estadoOperativo, zonaOperacion);
        unidades.agregar(nueva);
        registrarAccion("Registrar unidad " + nueva.getUuid(), () -> unidades.eliminarElemento(nueva));
        return nueva;
    }

    public SolicitudAsistencia crearSolicitud(Cliente cliente, String ubicacion,  CongestionVial congestionVial, NivelRiesgo nivelRiesgo, GravedadAveria gravedadAveria) {
        if (cliente == null || !clientes.contiene(cliente)) {
            return null;
        }

        try {
            SolicitudAsistencia solicitud = new SolicitudAsistencia( siguienteIdSolicitud, cliente, ubicacion, congestionVial, nivelRiesgo, gravedadAveria );
            siguienteIdSolicitud++;
            solicitudes.agregar(solicitud);
            encolarPorPrioridad(solicitud);
            registrarAccion("Crear solicitud " + solicitud.getIdSolicitud(), () -> {
                if (!solicitudes.eliminarElemento(solicitud)) {
                    return false;
                }
                retirarDeColas(solicitud);
                return true;
            });
            return solicitud;

        } catch (IllegalArgumentException e) {
            return null;
        }
    }
    
    private void encolarPorPrioridad(SolicitudAsistencia solicitud) {
        if (solicitud == null || solicitud.getEstadoSolicitud() != EstadoSolicitud.PENDIENTE) {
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

    public boolean asignarSolicitud(SolicitudAsistencia solicitud, UnidadMovil unidad, Tecnico tecnico) {
        if (solicitud == null || unidad == null || tecnico == null|| !solicitudes.contiene(solicitud)
        		|| !unidades.contiene(unidad) || !tecnicos.contiene(tecnico)) {
            return false;
        }

        if (solicitud.getEstadoSolicitud() != EstadoSolicitud.PENDIENTE) {
            return false;
        }

        // Reglas 10 y 11: solo se atiende la que le toca según prioridad y orden de llegada
        if (solicitud != obtenerSiguienteSolicitud()) {
            return false;
        }

        Integer codigoMaletin = maletinesDisponibles.peek();
        if (codigoMaletin == null || !solicitud.asignarRecursos(unidad, tecnico, codigoMaletin)) {
            return false;
        }

        if (!solicitud.marcarAtendida()) {
            return false;
        }

        maletinesDisponibles.pop();
        retirarDeColas(solicitud);
        registrarAccion("Asignar solicitud " + solicitud.getIdSolicitud(), () -> {
            if (!solicitud.revertirAsignacion()) {
                return false;
            }
            maletinesDisponibles.push(codigoMaletin);
            reconstruirColas();
            return true;
        });
        return true;
    }

    public boolean solucionarSolicitud(SolicitudAsistencia solicitud) {
        if (solicitud == null || !solicitudes.contiene(solicitud)) {
            return false;
        }

        if (solicitud.getEstadoSolicitud() != EstadoSolicitud.ATENDIDA || solicitud.getUnidadAsignada() == null || solicitud.getTecnicoAsignado() == null) {
            return false;
        }

        UnidadMovil unidad = solicitud.getUnidadAsignada();
        Tecnico tecnico = solicitud.getTecnicoAsignado();

        MaletinRepuesto maletin = solicitud.getMaletinAsignado();
        Repuesto repuesto = pilaRepuestos.peek();
        if (maletin == null || repuesto == null || !solicitud.marcarSolucionada(repuesto)) {
            return false;
        }

        pilaRepuestos.pop();
        pilaAuditoriaMaletines.push(maletin);
        registrarAccion("Finalizar solicitud " + solicitud.getIdSolicitud(), () -> {
            if (pilaAuditoriaMaletines.peek() != maletin || !unidades.contiene(unidad)
                    || !tecnicos.contiene(tecnico) || !solicitud.revertirSolucion()) {
                return false;
            }
            pilaAuditoriaMaletines.pop();
            pilaRepuestos.push(repuesto);
            return true;
        });

        retirarDeColas(solicitud);
        return true;
    }

    public MaletinRepuesto auditarSiguienteMaletin(MaletinRepuesto.Auditoria estadoFinal) {
        if (pilaAuditoriaMaletines.estaVacia() || (estadoFinal != MaletinRepuesto.Auditoria.REVISADO && estadoFinal != MaletinRepuesto.Auditoria.DESCARTADO)) {
            return null;
        }

        MaletinRepuesto tope = pilaAuditoriaMaletines.pop();
        tope.setAuditoria(estadoFinal);
        maletinesAuditados.agregar(tope);
        boolean reutilizable = estadoFinal == MaletinRepuesto.Auditoria.REVISADO;
        int codigoMaletin = tope.getCodigoMaletin();
        if (reutilizable) {
            maletinesDisponibles.push(codigoMaletin);
        }

        registrarAccion("Auditar maletín " + codigoMaletin, () -> {
            if (reutilizable && (maletinesDisponibles.estaVacia()
                    || maletinesDisponibles.peek() != codigoMaletin)) {
                return false;
            }
            if (!maletinesAuditados.eliminarElemento(tope)) {
                return false;
            }
            if (reutilizable) {
                maletinesDisponibles.pop();
            }
            tope.setAuditoria(MaletinRepuesto.Auditoria.EN_AUDITORIA);
            pilaAuditoriaMaletines.push(tope);
            return true;
        });
        return tope;
    }

    public int registrarMaletin() {
        int codigo = siguienteCodigoMaletin++;
        maletinesDisponibles.push(codigo);
        registrarAccion("Registrar maletín " + codigo, () -> {
            if (maletinesDisponibles.estaVacia() || maletinesDisponibles.peek() != codigo) {
                return false;
            }
            maletinesDisponibles.pop();
            return true;
        });
        return codigo;
    }

    public boolean hayMaletinesDisponibles() {
        return !maletinesDisponibles.estaVacia();
    }

    public Pila<Integer> getMaletinesDisponibles() {
        return maletinesDisponibles;
    }

    public ListaEnlazada<MaletinRepuesto> getMaletinesAuditados() {
        return maletinesAuditados;
    }
    
    public SolicitudAsistencia obtenerSiguienteSolicitud() {
        if (!critica.estaVacia()) {
            return critica.verFrente();
        }

        if (!prioritaria.estaVacia()) {
            return prioritaria.verFrente();
        }

        if (!ordinaria.estaVacia()) {
            return ordinaria.verFrente();
        }

        return null;
    }
    
    public boolean asignarSiguienteSolicitud(UnidadMovil unidad, Tecnico tecnico) {
        SolicitudAsistencia solicitud = obtenerSiguienteSolicitud();

        if (solicitud == null) {
            return false;
        }

        return asignarSolicitud(solicitud, unidad, tecnico);
    }
    
    public ListaEnlazada<SolicitudAsistencia> obtenerSolicitudesPendientes() {
        ListaEnlazada<SolicitudAsistencia> pendientes = new ListaEnlazada<>();

        Nodo<SolicitudAsistencia> actual = solicitudes.getCabeza();

        while (actual != null) {
            if (actual.getDato().getEstadoSolicitud() == EstadoSolicitud.PENDIENTE) {
                pendientes.agregar(actual.getDato());
            }

            actual = actual.getSiguiente();
        }

        return pendientes;
    }
    
    public ListaEnlazada<SolicitudAsistencia> obtenerSolicitudesAtendidas() {
        ListaEnlazada<SolicitudAsistencia> resultado = new ListaEnlazada<>();

        Nodo<SolicitudAsistencia> actual = solicitudes.getCabeza();

        while (actual != null) {
            SolicitudAsistencia solicitud = actual.getDato();
            if (solicitud.getEstadoSolicitud().name().equals("ATENDIDA")) {
                resultado.agregar(solicitud);
            }

            actual = actual.getSiguiente();
        }

        return resultado;
    }

    private void retirarDeColas(SolicitudAsistencia solicitud) {
        retirarDeCola(ordinaria, solicitud);
        retirarDeCola(prioritaria, solicitud);
        retirarDeCola(critica, solicitud);
    }

    private void retirarDeCola(Cola<SolicitudAsistencia> cola, SolicitudAsistencia solicitud) {
        Cola<SolicitudAsistencia> auxiliar = new Cola<>();

        while (!cola.estaVacia()) {
            SolicitudAsistencia actual = cola.desencolar();

            if (actual != solicitud) {
                auxiliar.encolar(actual);
            }
        }

        while (!auxiliar.estaVacia()) {
            cola.encolar(auxiliar.desencolar());
        }
    }

    private boolean existeCliente(int cc) {
        Nodo<Cliente> actual = clientes.getCabeza();

        while (actual != null) {
            if (actual.getDato().getCc() == cc) {
                return true;
            }
            actual = actual.getSiguiente();
        }

        return false;
    }

    private boolean existeTecnico(String idTecnico) {
        Nodo<Tecnico> actual = tecnicos.getCabeza();

        while (actual != null) {
            if (actual.getDato().getIdTecnico().equals(idTecnico)) {
                return true;
            }
            actual = actual.getSiguiente();
        }

        return false;
    }
    
    public ListaEnlazada<Tecnico> obtenerTecnicosDisponibles() {
        ListaEnlazada<Tecnico> disponibles = new ListaEnlazada<>();

        Nodo<Tecnico> actual = tecnicos.getCabeza();

        while (actual != null) {
            if (actual.getDato().isDisponible()) {
                disponibles.agregar(actual.getDato());
            }

            actual = actual.getSiguiente();
        }

        return disponibles;
    }
    
    public ListaEnlazada<UnidadMovil> obtenerUnidadesDisponibles() {
        ListaEnlazada<UnidadMovil> disponibles = new ListaEnlazada<>();

        Nodo<UnidadMovil> actual = unidades.getCabeza();

        while (actual != null) {
            if (actual.getDato().puedeAsignarse()) {
                disponibles.agregar(actual.getDato());
            }

            actual = actual.getSiguiente();
        }

        return disponibles;
    }
    

	public Cliente buscarClientePorCC(int cc) {
	    Nodo<Cliente> actual = clientes.getCabeza();
	
	    while (actual != null) {
	        if (actual.getDato().getCc() == cc) {
	            return actual.getDato();
	        }
	
	        actual = actual.getSiguiente();
	    }
	
	    return null;
	}
	
	public Tecnico buscarTecnicoPorId(String idTecnico) {
	    if (idTecnico == null) {
	        return null;
	    }
	
	    Nodo<Tecnico> actual = tecnicos.getCabeza();
	
	    while (actual != null) {
	        if (actual.getDato().getIdTecnico().equals(idTecnico)) {
	            return actual.getDato();
	        }
	
	        actual = actual.getSiguiente();
	    }
	
	    return null;
	}
	
	public UnidadMovil buscarUnidadPorUUID(String uuid) {
	    if (uuid == null) {
	        return null;
	    }
	
	    Nodo<UnidadMovil> actual = unidades.getCabeza();
	
	    while (actual != null) {
	        if (actual.getDato().getUuid().toString().equals(uuid)) {
	            return actual.getDato();
	        }
	
	        actual = actual.getSiguiente();
	    }
	
	    return null;
	}

	public SolicitudAsistencia buscarSolicitudPorId(int idSolicitud) {
	    Nodo<SolicitudAsistencia> actual = solicitudes.getCabeza();
	
	    while (actual != null) {
	        if (actual.getDato().getIdSolicitud() == idSolicitud) {
	            return actual.getDato();
	        }
	
	        actual = actual.getSiguiente();
	    }
	
	    return null;
	}
	
	public boolean existeSolicitud(int idSolicitud) {
	    return buscarSolicitudPorId(idSolicitud) != null;
	}
	
	public ListaEnlazada<SolicitudAsistencia> getSolicitudesPendientes() {
	    return obtenerSolicitudesPendientes();
	}
	
	public ListaEnlazada<Tecnico> obtenerTodosLosTecnicos() {
	    return tecnicos;
	}
	
	public ListaEnlazada<UnidadMovil> obtenerTodasLasUnidades() {
	    return unidades;
	}
	
	public boolean eliminarCliente(int cc) {
	    Cliente cliente = buscarClientePorCC(cc);
	    if (cliente == null) {
	        return false;
	    }
	
	    Nodo<SolicitudAsistencia> actual = solicitudes.getCabeza();
	
	    while (actual != null) {
	        if (actual.getDato().getCliente() == cliente) {
	            return false;
	        }
	
	        actual = actual.getSiguiente();
	    }
	
	    return eliminarConDeshacer(clientes, cliente, "Eliminar cliente " + cc);
	}
	
	public boolean eliminarTecnico(String idTecnico) {
	    Tecnico tecnico = buscarTecnicoPorId(idTecnico);

	    if (tecnico == null) {
	        return false;
	    }

	    if (tecnico.isDisponible()) {
	        return eliminarConDeshacer(tecnicos, tecnico, "Eliminar técnico " + idTecnico);
	    }

	    if (tecnico.getEstadoVigente() == Tecnico.EstadoVigente.INACTIVO) {
	        return eliminarConDeshacer(tecnicos, tecnico, "Eliminar técnico " + idTecnico);
	    }

	    return false;
	}
	
	public boolean eliminarUnidad(String uuid) {
	    UnidadMovil unidad = buscarUnidadPorUUID(uuid);
	    if (unidad == null || !unidad.puedeAsignarse()) {
	        return false;
	    }
	
	    return eliminarConDeshacer(unidades, unidad, "Eliminar unidad " + uuid);
	}
	
	public boolean eliminarSolicitud(int idSolicitud) {
	    SolicitudAsistencia solicitud = buscarSolicitudPorId(idSolicitud);
	    if (solicitud == null|| solicitud.getEstadoSolicitud() != EstadoSolicitud.PENDIENTE) {
	        return false;
	    }
	
	    retirarDeColas(solicitud);
	
	    return eliminarConDeshacer(solicitudes, solicitud, "Eliminar solicitud " + idSolicitud);
	}
    public boolean actualizarPrioridad(SolicitudAsistencia solicitud, CongestionVial congestion,
            NivelRiesgo riesgo, GravedadAveria gravedad) {
        if (solicitud == null || congestion == null || riesgo == null || gravedad == null || !solicitudes.contiene(solicitud)
        		|| solicitud.getEstadoSolicitud() != EstadoSolicitud.PENDIENTE) {
            return false;
        }
        CongestionVial congestionAnterior = solicitud.getCongestionVial();
        NivelRiesgo riesgoAnterior = solicitud.getNivelRiesgo();
        GravedadAveria gravedadAnterior = solicitud.getGravedadAveria();
        solicitud.setCongestionVial(congestion);
        solicitud.setNivelRiesgo(riesgo);
        solicitud.setGravedadAveria(gravedad);
        reconstruirColas();
        registrarAccion("Actualizar prioridad de solicitud " + solicitud.getIdSolicitud(), () -> {
            solicitud.setCongestionVial(congestionAnterior);
            solicitud.setNivelRiesgo(riesgoAnterior);
            solicitud.setGravedadAveria(gravedadAnterior);
            reconstruirColas();
            return true;
        });
        return true;
    }

    private void reconstruirColas() {
        ordinaria = new Cola<>();
        prioritaria = new Cola<>();
        critica = new Cola<>();

        Nodo<SolicitudAsistencia> actual = solicitudes.getCabeza();
        while (actual != null) {
            encolarPorPrioridad(actual.getDato());
            actual = actual.getSiguiente();
        }
    }
    
    public boolean prepararRepuesto(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return false;
        }
        Repuesto nuevo = new Repuesto(siguienteCodigoRepuesto++, nombre);
        pilaRepuestos.push(nuevo);

        registrarAccion("Preparar repuesto " + nombre, () -> {
            if (pilaRepuestos.peek() != nuevo) {
                return false;
            }
            pilaRepuestos.pop();
            return true;
        });
        return true;
    }

    public boolean hayRepuestosDisponibles() {
        return !pilaRepuestos.estaVacia();
    }

    public Pila<Repuesto> getPilaRepuestos() {
        return pilaRepuestos;
    }
    
    private void registrarAccion(String descripcion, Deshacer.Reversion reversion) {
        pilaUndo.push(new Deshacer(descripcion, reversion));
    }
    


    public ListaEnlazada<Cliente> getClientes() {
        return clientes;
    }

    public ListaEnlazada<Tecnico> getTecnicos() {
        return tecnicos;
    }

    public ListaEnlazada<SolicitudAsistencia> getSolicitudes() {
        return solicitudes;
    }

    public ListaEnlazada<UnidadMovil> getUnidades() {
        return unidades;
    }

    public Cola<SolicitudAsistencia> getOrdinaria() {
        return ordinaria;
    }

    public Cola<SolicitudAsistencia> getPrioritaria() {
        return prioritaria;
    }

    public Cola<SolicitudAsistencia> getCritica() {
        return critica;
    }
    
    public Pila<MaletinRepuesto> getPilaAuditoriaMaletines() {
        return pilaAuditoriaMaletines;
    }
    

    public boolean deshacerUltimaAccion() {
        Deshacer ultima = pilaUndo.peek();
        if (ultima == null || !ultima.deshacer()) {
            return false;
        }
        pilaUndo.pop();
        return true;
    }

    public String[] obtenerHistorialDeshacer() {
        String[] historial = new String[pilaUndo.getTamanio()];
        Pila<Deshacer> auxiliar = new Pila<>();
        int i = 0;
        while (!pilaUndo.estaVacia()) {
            Deshacer accion = pilaUndo.pop();
            historial[i++] = accion.getDescripcion();
            auxiliar.push(accion);
        }
        while (!auxiliar.estaVacia()) {
            pilaUndo.push(auxiliar.pop());
        }
        return historial;
    }

    private <T> boolean eliminarConDeshacer(ListaEnlazada<T> lista, T dato, String descripcion) {
        int posicion = 0;
        Nodo<T> actual = lista.getCabeza();
        while (actual != null && actual.getDato() != dato) {
            posicion++;
            actual = actual.getSiguiente();
        }
        if (actual == null || !lista.eliminarElemento(dato)) {
            return false;
        }
        final int posicionOriginal = posicion;
        registrarAccion(descripcion, () -> {
            if (!lista.insertarEn(posicionOriginal, dato)) {
                return false;
            }
            if (dato instanceof SolicitudAsistencia) {
                reconstruirColas();
            }
            return true;
        });
        return true;
    }

    public boolean actualizarEstadoUnidad(UnidadMovil unidad, EstadoOperativo nuevoEstado) {
        if (unidad == null || nuevoEstado == null || !unidades.contiene(unidad)) {
            return false;
        }
        EstadoOperativo anterior = unidad.getEstadoOperativo();
        if (!unidad.cambiarEstadoOperativo(nuevoEstado)) {
            return false;
        }
        if (anterior != nuevoEstado) {
            registrarAccion("Cambiar estado de unidad " + unidad.getUuid(),
                    () -> unidad.cambiarEstadoOperativo(anterior));
        }
        return true;
    }

}