
package co.edu.udistrital.controlador;

import co.edu.udistrital.modelo.*;
import co.edu.udistrital.modelo.Cliente.*;
import co.edu.udistrital.modelo.SolicitudAsistencia.*;
import co.edu.udistrital.modelo.Tecnico.*;
import co.edu.udistrital.modelo.UnidadMovil.*;
import co.edu.udistrital.modelo.estructuras.*;

/**
 * Gestiona las entidades y las reglas de negocio del sistema. Conserva los registros en listas enlazadas propias, organiza las solicitudes en tres colas FIFO y utiliza pilas LIFO para auditorías, repuestos, maletines disponibles y reversión de operaciones.
 */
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

    /**
     * Inicializa las listas, colas, pilas y contadores del sistema.
     */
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
    
    

	/**
	 * Carga registros de ejemplo para clientes, técnicos, unidades, solicitudes, maletines y repuestos; al finalizar vacía el historial de Deshacer.
	 */
	public void cargarDatosPrueba() {
	
	    Cliente cliente1 = registrarCliente(1001001, "Ana Pérez", TipoCliente.PARTICULAR, 6010001);
	    Cliente cliente2 = registrarCliente( 1001002, "Carlos López",TipoCliente.FLOTA, 6010002);
	    Cliente cliente3 = registrarCliente( 1001003, "María Gómez", TipoCliente.ASEGURADORA, 6010003);
	
	    registrarTecnico("TEC001", "Andrés Torres", Especialidad.MECANICA_GENERAL, "Disponible", "Norte", EstadoVigente.ACTIVO);
	    registrarTecnico("TEC002", "Laura García", Especialidad.NEUMATICOS_Y_FRENOS,"Disponible", "Sur", EstadoVigente.ACTIVO);
	   
	    registrarUnidadMovil(CategoriaUnidad.GRUA, EstadoOperativo.LISTA_PARA_DESPACHO, "Norte");
	    registrarUnidadMovil(CategoriaUnidad.VEHICULO_UTILITARIO, EstadoOperativo.LISTA_PARA_DESPACHO, "Sur");
	    registrarUnidadMovil(CategoriaUnidad.COCHE_LIGERO, EstadoOperativo.MANTENIMIENTO, "Centro");
	
	    crearSolicitud(cliente1, "Suba", CongestionVial.BAJA, NivelRiesgo.BAJO, GravedadAveria.LEVE);
	    crearSolicitud(cliente2, "Autopista Norte", CongestionVial.ALTA, NivelRiesgo.ALTO, GravedadAveria.GRAVE);
	    crearSolicitud(cliente3, "Kennedy", CongestionVial.MEDIA, NivelRiesgo.MEDIO, GravedadAveria.LEVE);
	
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


    /**
     * Valida la cédula y evita duplicados; registra el cliente y su acción de reversión.
     * @param cc cédula del cliente.
     * @param nombre nombre que se desea registrar.
     * @param tipoCliente categoría del cliente.
     * @param telefono número telefónico positivo.
     * @return cliente registrado o {@code null} si los datos se rechazan.
     */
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

    /**
     * Valida el identificador y evita duplicados; registra el técnico y su acción de reversión.
     * @param idTecnico identificador del técnico.
     * @param nombre nombre que se desea registrar.
     * @param especialidad especialidad del técnico.
     * @param situacionActual descripción de la situación actual.
     * @param sectorPatrullaje sector de patrullaje.
     * @param estadoVigente estado administrativo del técnico.
     * @return técnico registrado o {@code null} si los datos se rechazan.
     */
    public Tecnico registrarTecnico(String idTecnico, String nombre, Especialidad especialidad, String situacionActual,  String sectorPatrullaje,  EstadoVigente estadoVigente) {
        if (idTecnico == null || idTecnico.isBlank() || existeTecnico(idTecnico)) {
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

    /**
     * Registra una unidad con UUID y agrega la acción de reversión.
     * @param categoria categoría de la unidad.
     * @param estadoOperativo estado operativo de la unidad.
     * @param zonaOperacion zona de operación.
     * @return unidad registrada o {@code null} si los datos se rechazan.
     */
    public UnidadMovil registrarUnidadMovil(CategoriaUnidad categoria,  EstadoOperativo estadoOperativo, String zonaOperacion) {
        if (categoria == null || estadoOperativo == null || zonaOperacion == null || zonaOperacion.isBlank()) {
            return null;
        }

        UnidadMovil nueva = new UnidadMovil( categoria, estadoOperativo, zonaOperacion);
        unidades.agregar(nueva);
        registrarAccion("Registrar unidad " + nueva.getUuid(), () -> unidades.eliminarElemento(nueva));
        return nueva;
    }

    /**
     * Valida la vinculación con un cliente registrado, calcula el triage, encola la solicitud y registra su reversión.
     * @param cliente cliente asociado a la solicitud.
     * @param ubicacion ubicación de la incidencia.
     * @param congestionVial nivel de congestión vial.
     * @param nivelRiesgo nivel de riesgo.
     * @param gravedadAveria gravedad de la avería.
     * @return solicitud creada o {@code null} si los datos se rechazan.
     */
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

    /**
     * Verifica que los registros existan y que la solicitud esté pendiente. Asigna unidad, técnico y código de maletín, marca la solicitud atendida y registra la reversión. Si no puede marcarla atendida, revierte la asignación. La selección manual no comprueba el orden de las colas.
     * @param solicitud solicitud de asistencia.
     * @param unidad unidad móvil.
     * @param tecnico técnico encargado.
     * @return {@code true} si se asigna; {@code false} si no cumple las condiciones.
     */
    public boolean asignarSolicitud(SolicitudAsistencia solicitud, UnidadMovil unidad, Tecnico tecnico) {

        if (solicitud == null || unidad == null || tecnico == null || !solicitudes.contiene(solicitud) || !unidades.contiene(unidad)
        		|| !tecnicos.contiene(tecnico)) {
            return false;
        }
        if (solicitud.getEstadoSolicitud() != EstadoSolicitud.PENDIENTE) {
            return false;
        }

        Integer codigoMaletin = maletinesDisponibles.peek();
        if (codigoMaletin == null || !solicitud.asignarRecursos(unidad, tecnico, codigoMaletin)) {
            return false;
        }
        if (!solicitud.marcarAtendida()) {
            solicitud.revertirAsignacion();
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
    
    /**
     * Finaliza una solicitud atendida con el repuesto del tope, libera los recursos, apila el maletín para auditoría y registra la reversión.
     * @param solicitud solicitud de asistencia.
     * @return {@code true} si se finaliza; {@code false} si no procede.
     */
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

    /**
     * Retira el último maletín apilado para auditoría, guarda el resultado en el historial y reincorpora su código si se revisó. Registra la reversión.
     * @param estadoFinal resultado de auditoría: REVISADO o DESCARTADO.
     * @return registro auditado o {@code null} si la pila está vacía o el resultado es inválido.
     */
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
            if (reutilizable && (maletinesDisponibles.estaVacia() || maletinesDisponibles.peek() != codigoMaletin)) {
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

    /**
     * Genera un código de maletín, lo apila como disponible y registra la reversión.
     * @return código generado.
     */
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

    /**
     * Comprueba si existe al menos un código de maletín disponible.
     * @return {@code true} si la pila correspondiente no está vacía.
     */
    public boolean hayMaletinesDisponibles() {
        return !maletinesDisponibles.estaVacia();
    }

    /**
     * Proporciona acceso a la estructura interna de códigos de maletines disponibles.
     * @return estructura interna de códigos de maletines disponibles, no una copia.
     */
    public Pila<Integer> getMaletinesDisponibles() {
        return maletinesDisponibles;
    }

    /**
     * Proporciona acceso a la estructura interna de registros de maletines auditados.
     * @return estructura interna de registros de maletines auditados, no una copia.
     */
    public ListaEnlazada<MaletinRepuesto> getMaletinesAuditados() {
        return maletinesAuditados;
    }
    
    /**
     * Consulta el frente de la primera cola no vacía en el orden crítica, prioritaria y ordinaria.
     * @return siguiente solicitud o {@code null} si no hay solicitudes pendientes.
     */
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
    
    /**
     * Delega la asignación de la siguiente solicitud según la prioridad global.
     * @param unidad unidad móvil.
     * @param tecnico técnico encargado.
     * @return {@code true} si se asigna; {@code false} si no procede.
     */
    public boolean asignarSiguienteSolicitud(UnidadMovil unidad, Tecnico tecnico) {
        SolicitudAsistencia solicitud = obtenerSiguienteSolicitud();

        if (solicitud == null) {
            return false;
        }

        return asignarSolicitud(solicitud, unidad, tecnico);
    }
    
    /**
     * Recorre los registros y selecciona las solicitudes pendientes.
     * @return nueva lista de solicitudes pendientes, en el orden del registro.
     */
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
    
    /**
     * Selecciona las solicitudes cuyo estado es ATENDIDA.
     * @return nueva lista de solicitudes en atención.
     */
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
    
    /**
     * Selecciona los técnicos que pueden atender un servicio.
     * @return nueva lista de técnicos disponibles.
     */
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
    
    /**
     * Selecciona las unidades que pueden asignarse.
     * @return nueva lista de unidades asignables.
     */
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
    

	/**
	 * Busca un cliente por su cédula.
	 * @param cc cédula del cliente.
	 * @return cliente encontrado o {@code null} si no existe.
	 */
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
	
	/**
	 * Busca un técnico por su identificador.
	 * @param idTecnico identificador del técnico.
	 * @return técnico encontrado o {@code null} si no existe.
	 */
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
	
	/**
	 * Busca una unidad por la representación textual de su UUID.
	 * @param uuid representación textual del UUID de la unidad.
	 * @return unidad encontrada o {@code null} si no existe.
	 */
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

	/**
	 * Busca una solicitud por su identificador.
	 * @param idSolicitud identificador de la solicitud.
	 * @return solicitud encontrada o {@code null} si no existe.
	 */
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
	
	/**
	 * Comprueba si hay una solicitud con el identificador dado.
	 * @param idSolicitud identificador de la solicitud.
	 * @return {@code true} si existe; {@code false} en caso contrario.
	 */
	public boolean existeSolicitud(int idSolicitud) {
	    return buscarSolicitudPorId(idSolicitud) != null;
	}
	
	/**
	 * Delega la consulta de las solicitudes pendientes.
	 * @return nueva lista de solicitudes pendientes.
	 */
	public ListaEnlazada<SolicitudAsistencia> getSolicitudesPendientes() {
	    return obtenerSolicitudesPendientes();
	}
	
	/**
	 * Expone los registros de técnicos.
	 * @return lista interna de técnicos.
	 */
	public ListaEnlazada<Tecnico> obtenerTodosLosTecnicos() {
	    return tecnicos;
	}
	
	/**
	 * Expone los registros de unidades.
	 * @return lista interna de unidades.
	 */
	public ListaEnlazada<UnidadMovil> obtenerTodasLasUnidades() {
	    return unidades;
	}
	
	/**
	 * Elimina un cliente solo si existe y ninguna solicitud conserva su referencia; registra la reversión.
	 * @param cc cédula del cliente.
	 * @return {@code true} si se elimina; {@code false} si no procede.
	 */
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
	
	/**
	 * Elimina un técnico disponible o inactivo solo si no atiende un servicio; registra la reversión.
	 * @param idTecnico identificador del técnico.
	 * @return {@code true} si se elimina; {@code false} si no procede.
	 */
	public boolean eliminarTecnico(String idTecnico) {
	    Tecnico tecnico = buscarTecnicoPorId(idTecnico);

	    if (tecnico == null || tecnico.isEnServicio()) {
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
	
	/**
	 * Elimina una unidad registrada que puede asignarse; registra la reversión.
	 * @param uuid representación textual del UUID de la unidad.
	 * @return {@code true} si se elimina; {@code false} si no procede.
	 */
	public boolean eliminarUnidad(String uuid) {
	    UnidadMovil unidad = buscarUnidadPorUUID(uuid);
	    if (unidad == null || !unidad.puedeAsignarse()) {
	        return false;
	    }
	
	    return eliminarConDeshacer(unidades, unidad, "Eliminar unidad " + uuid);
	}
	
	/**
	 * Elimina una solicitud pendiente de las colas y del registro; registra la reversión.
	 * @param idSolicitud identificador de la solicitud.
	 * @return {@code true} si se elimina; {@code false} si no procede.
	 */
	public boolean eliminarSolicitud(int idSolicitud) {
	    SolicitudAsistencia solicitud = buscarSolicitudPorId(idSolicitud);
	    if (solicitud == null|| solicitud.getEstadoSolicitud() != EstadoSolicitud.PENDIENTE) {
	        return false;
	    }
	
	    retirarDeColas(solicitud);
	
	    return eliminarConDeshacer(solicitudes, solicitud, "Eliminar solicitud " + idSolicitud);
	}
    /**
     * Actualiza las condiciones de una solicitud pendiente, recalcula el triage, reconstruye las colas y registra la reversión.
     * @param solicitud solicitud de asistencia.
     * @param congestion nivel de congestión vial.
     * @param riesgo nivel de riesgo.
     * @param gravedad gravedad de la avería.
     * @return {@code true} si se actualiza; {@code false} si no procede.
     */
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
    
    /**
     * Crea y apila un repuesto con código consecutivo; registra la reversión.
     * @param nombre nombre que se desea registrar.
     * @return {@code true} si se prepara; {@code false} si el nombre es inválido.
     */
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

    /**
     * Comprueba si existe al menos un repuesto preparado.
     * @return {@code true} si la pila correspondiente no está vacía.
     */
    public boolean hayRepuestosDisponibles() {
        return !pilaRepuestos.estaVacia();
    }

    /**
     * Proporciona acceso a la estructura interna de repuestos preparados.
     * @return estructura interna de repuestos preparados, no una copia.
     */
    public Pila<Repuesto> getPilaRepuestos() {
        return pilaRepuestos;
    }
    
    private void registrarAccion(String descripcion, Deshacer.Reversion reversion) {
        pilaUndo.push(new Deshacer(descripcion, reversion));
    }

    /**
     * Proporciona acceso a la estructura interna de clientes.
     * @return estructura interna de clientes, no una copia.
     */
    public ListaEnlazada<Cliente> getClientes() {
        return clientes;
    }

    /**
     * Proporciona acceso a la estructura interna de técnicos.
     * @return estructura interna de técnicos, no una copia.
     */
    public ListaEnlazada<Tecnico> getTecnicos() {
        return tecnicos;
    }

    /**
     * Proporciona acceso a la estructura interna de solicitudes.
     * @return estructura interna de solicitudes, no una copia.
     */
    public ListaEnlazada<SolicitudAsistencia> getSolicitudes() {
        return solicitudes;
    }

    /**
     * Proporciona acceso a la estructura interna de unidades.
     * @return estructura interna de unidades, no una copia.
     */
    public ListaEnlazada<UnidadMovil> getUnidades() {
        return unidades;
    }

    /**
     * Proporciona acceso a la estructura interna de solicitudes ordinarias.
     * @return estructura interna de solicitudes ordinarias, no una copia.
     */
    public Cola<SolicitudAsistencia> getOrdinaria() {
        return ordinaria;
    }

    /**
     * Proporciona acceso a la estructura interna de solicitudes prioritarias.
     * @return estructura interna de solicitudes prioritarias, no una copia.
     */
    public Cola<SolicitudAsistencia> getPrioritaria() {
        return prioritaria;
    }

    /**
     * Proporciona acceso a la estructura interna de solicitudes críticas.
     * @return estructura interna de solicitudes críticas, no una copia.
     */
    public Cola<SolicitudAsistencia> getCritica() {
        return critica;
    }
    
    /**
     * Proporciona acceso a la estructura interna de maletines pendientes de auditoría.
     * @return estructura interna de maletines pendientes de auditoría, no una copia.
     */
    public Pila<MaletinRepuesto> getPilaAuditoriaMaletines() {
        return pilaAuditoriaMaletines;
    }
    
    /**
     * Intenta revertir la acción situada en el tope y solo la retira si la reversión resulta exitosa.
     * @return {@code true} si se revierte; {@code false} si la pila está vacía o la reversión falla.
     */
    public boolean deshacerUltimaAccion() {
        Deshacer ultima = pilaUndo.peek();
        if (ultima == null || !ultima.deshacer()) {
            return false;
        }
        pilaUndo.pop();
        return true;
    }

    /**
     * Consulta la descripción de las acciones del tope al fondo y restaura el orden de la pila.
     * @return arreglo con las descripciones de las acciones pendientes de revertir.
     */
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

    /**
     * Solicita el cambio de estado operativo de una unidad registrada y guarda la reversión si el estado cambia.
     * @param unidad unidad móvil.
     * @param nuevoEstado nuevo estado operativo de la unidad.
     * @return {@code true} si la unidad acepta la operación; {@code false} si no procede.
     */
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