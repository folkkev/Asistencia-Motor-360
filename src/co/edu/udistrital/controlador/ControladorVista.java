package co.edu.udistrital.controlador;

import java.time.LocalDate;

import co.edu.udistrital.modelo.*;
import co.edu.udistrital.modelo.estructuras.*;

/**
 * Intermediario entre la interfaz gráfica y el controlador del modelo. Convierte los datos de los formularios, delega las operaciones y prepara arreglos para las tablas de la vista.
 */
public class ControladorVista {

    private final ControlladorModelo controladorModelo;

    /**
     * Establece el controlador del modelo al que se delegan las operaciones.
     * @param controladorModelo controlador que gestiona las entidades y operaciones de negocio.
     */
    public ControladorVista(ControlladorModelo controladorModelo) {
        this.controladorModelo = controladorModelo;
    }

    /**
     * Proporciona las opciones de tipos de cliente para los formularios.
     * @return arreglo con los nombres de las constantes de la enumeración.
     */
    public String[] obtenerTiposCliente() {
    		Cliente.TipoCliente[] tipos = Cliente.TipoCliente.values();
        String[] resultado = new String[tipos.length];

        for (int i = 0; i < tipos.length; i++) {
            resultado[i] = tipos[i].name();
        }

        return resultado;
    }

    /**
     * Convierte la cédula, el teléfono de tipo long y el tipo de cliente; solicita el registro.
     * @param cc cédula del cliente en formato de texto.
     * @param nombre nombre que se desea registrar.
     * @param tipo nombre de la constante del tipo de cliente.
     * @param telefono número telefónico positivo en formato de texto.
     * @return {@code true} si se registra; {@code false} si los datos son inválidos o el registro es rechazado.
     */
    public boolean registrarClienteDesdeVista(String cc, String nombre, String tipo, String telefono) {
        try {
            return controladorModelo.registrarCliente( Integer.parseInt(cc), nombre, Cliente.TipoCliente.valueOf(tipo), Long.parseLong(telefono)) != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Prepara los registros de clientes para la tabla.
     * @return matriz de filas con cédula, nombre, tipo y teléfono.
     */
    public String[][] obtenerDatosClientes() {
        ListaEnlazada<Cliente> lista = controladorModelo.getClientes();
        String[][] datos = new String[lista.getTamanio()][4];

        Nodo<Cliente> actual = lista.getCabeza();
        int i = 0;

        while (actual != null) {
            Cliente cliente = actual.getDato();
            datos[i][0] = String.valueOf(cliente.getCc());
            datos[i][1] = cliente.getNombre();
            datos[i][2] = cliente.getTipoCliente().name();
            datos[i][3] = String.valueOf(cliente.getTelefono());

            i++;
            actual = actual.getSiguiente();
        }

        return datos;
    }

    /**
     * Proporciona las opciones de especialidades técnicas para los formularios.
     * @return arreglo con los nombres de las constantes de la enumeración.
     */
    public String[] obtenerEspecialidades() {
        Tecnico.Especialidad[] valores = Tecnico.Especialidad.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    /**
     * Proporciona las opciones de estados administrativos del técnico para los formularios.
     * @return arreglo con los nombres de las constantes de la enumeración.
     */
    public String[] obtenerEstadosTecnico() {
    		Tecnico.EstadoVigente[] valores = Tecnico.EstadoVigente.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    /**
     * Convierte la especialidad y el estado administrativo y solicita el registro del técnico.
     * @param id identificador del técnico.
     * @param nombre nombre que se desea registrar.
     * @param especialidad nombre de la constante correspondiente a especialidad del técnico.
     * @param situacion descripción de la situación actual del técnico.
     * @param sector sector de patrullaje.
     * @param estado nombre de la constante del estado correspondiente.
     * @return {@code true} si se registra; {@code false} si se rechaza o falla la conversión.
     */
    public boolean registrarTecnicoDesdeVista(String id, String nombre, String especialidad, String situacion, String sector, String estado) {

        try {
            return controladorModelo.registrarTecnico( id, nombre, Tecnico.Especialidad.valueOf(especialidad), situacion, sector, Tecnico.EstadoVigente.valueOf(estado)) != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Prepara los registros del personal técnico para la tabla.
     * @return matriz con identificador, nombre, especialidad, situación, sector y estado vigente.
     */
    public String[][] obtenerDatosTecnicos() {
        ListaEnlazada<Tecnico> lista = controladorModelo.getTecnicos();
        String[][] datos = new String[lista.getTamanio()][6];

        Nodo<Tecnico> actual = lista.getCabeza();
        int i = 0;

        while (actual != null) {
            Tecnico tecnico = actual.getDato();

            datos[i][0] = tecnico.getIdTecnico();
            datos[i][1] = tecnico.getNombre();
            datos[i][2] = tecnico.getEspecialidad().name();
            datos[i][3] = tecnico.getSituacionActual();
            datos[i][4] = tecnico.getSectorPatrullaje();
            datos[i][5] = tecnico.getEstadoVigente().name();

            i++;
            actual = actual.getSiguiente();
        }

        return datos;
    }

    /**
     * Prepara las opciones de técnicos disponibles.
     * @return matriz con identificador y nombre.
     */
    public String[][] obtenerTecnicosDisponibles() {
        ListaEnlazada<Tecnico> lista = controladorModelo.obtenerTecnicosDisponibles();
        String[][] datos = new String[lista.getTamanio()][2];

        Nodo<Tecnico> actual = lista.getCabeza();
        int i = 0;

        while (actual != null) {
            Tecnico tecnico = actual.getDato();

            datos[i][0] = tecnico.getIdTecnico();
            datos[i][1] = tecnico.getNombre();

            i++;
            actual = actual.getSiguiente();
        }

        return datos;
    }

    /**
     * Proporciona las opciones de categorías de unidad para los formularios.
     * @return arreglo con los nombres de las constantes de la enumeración.
     */
    public String[] obtenerCategoriasUnidad() {
    		UnidadMovil.CategoriaUnidad[] valores = UnidadMovil.CategoriaUnidad.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    /**
     * Proporciona las opciones de estados operativos de unidad para los formularios.
     * @return arreglo con los nombres de las constantes de la enumeración.
     */
    public String[] obtenerEstadosOperativos() {
    		UnidadMovil.EstadoOperativo[] valores = UnidadMovil.EstadoOperativo.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    /**
     * Convierte la categoría y el estado operativo y solicita el registro de la unidad.
     * @param categoria nombre de la constante correspondiente a categoría de la unidad.
     * @param estado nombre de la constante del estado correspondiente.
     * @param zona zona de operación.
     * @return {@code true} si se registra; {@code false} si se rechaza o falla la conversión.
     */
    public boolean registrarUnidadDesdeVista(String categoria, String estado, String zona) {
        try {
            return controladorModelo.registrarUnidadMovil( UnidadMovil.CategoriaUnidad.valueOf(categoria), UnidadMovil.EstadoOperativo.valueOf(estado), zona) != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Prepara los registros de unidades para la tabla.
     * @return matriz con UUID, categoría, estado operativo y zona.
     */
    public String[][] obtenerDatosUnidades() {
        ListaEnlazada<UnidadMovil> lista = controladorModelo.getUnidades();
        String[][] datos = new String[lista.getTamanio()][4];

        Nodo<UnidadMovil> actual = lista.getCabeza();
        int i = 0;

        while (actual != null) {
            UnidadMovil unidad = actual.getDato();

            datos[i][0] = unidad.getUuid().toString();
            datos[i][1] = unidad.getCategoria().name();
            datos[i][2] = unidad.getEstadoOperativo().name();
            datos[i][3] = unidad.getZona();

            i++;
            actual = actual.getSiguiente();
        }

        return datos;
    }

    /**
     * Prepara las opciones de unidades asignables.
     * @return matriz con UUID y categoría.
     */
    public String[][] obtenerUnidadesDisponibles() {
        ListaEnlazada<UnidadMovil> lista = controladorModelo.obtenerUnidadesDisponibles();
        String[][] datos = new String[lista.getTamanio()][2];

        Nodo<UnidadMovil> actual = lista.getCabeza();
        int i = 0;

        while (actual != null) {
            UnidadMovil unidad = actual.getDato();

            datos[i][0] = unidad.getUuid().toString();
            datos[i][1] = unidad.getCategoria().name();

            i++;
            actual = actual.getSiguiente();
        }

        return datos;
    }

    /**
     * Proporciona las opciones de niveles de congestión vial para los formularios.
     * @return arreglo con los nombres de las constantes de la enumeración.
     */
    public String[] obtenerCongestiones() {
    		SolicitudAsistencia.CongestionVial[] valores = SolicitudAsistencia.CongestionVial.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    /**
     * Proporciona las opciones de niveles de riesgo para los formularios.
     * @return arreglo con los nombres de las constantes de la enumeración.
     */
    public String[] obtenerNivelesRiesgo() {
    		SolicitudAsistencia.NivelRiesgo[] valores = SolicitudAsistencia.NivelRiesgo.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    /**
     * Proporciona las opciones de gravedades de avería para los formularios.
     * @return arreglo con los nombres de las constantes de la enumeración.
     */
    public String[] obtenerGravedadesAveria() {
    		SolicitudAsistencia.GravedadAveria[] valores = SolicitudAsistencia.GravedadAveria.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    /**
     * Busca al cliente, convierte las condiciones del triage y solicita la creación de la petición.
     * @param ccCliente cédula del cliente en formato de texto.
     * @param ubicacion ubicación de la incidencia.
     * @param congestion nombre de la constante correspondiente a nivel de congestión vial.
     * @param riesgo nombre de la constante correspondiente a nivel de riesgo.
     * @param gravedad nombre de la constante correspondiente a gravedad de la avería.
     * @return {@code true} si se crea; {@code false} si no existe el cliente, se rechazan los datos o falla la conversión.
     */
    public boolean crearSolicitudDesdeVista(String ccCliente,  String ubicacion, String congestion,  String riesgo, String gravedad) {
        try {
            Cliente cliente = controladorModelo.buscarClientePorCC(Integer.parseInt(ccCliente));
            if (cliente == null) {
                return false;
            }

            return controladorModelo.crearSolicitud(cliente, ubicacion, SolicitudAsistencia.CongestionVial.valueOf(congestion), 
            		SolicitudAsistencia.NivelRiesgo.valueOf(riesgo), SolicitudAsistencia.GravedadAveria.valueOf(gravedad)) != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Prepara los registros de solicitudes para la tabla.
     * @return matriz con identificador, cédula, ubicación, estado, prioridad y puntaje.
     */
    public String[][] obtenerDatosSolicitudes() {
        ListaEnlazada<SolicitudAsistencia> lista = controladorModelo.getSolicitudes();
        String[][] datos = new String[lista.getTamanio()][6];

        Nodo<SolicitudAsistencia> actual = lista.getCabeza();
        int i = 0;

        while (actual != null) {
            SolicitudAsistencia solicitud = actual.getDato();

            datos[i][0] = String.valueOf(solicitud.getIdSolicitud());
            datos[i][1] = String.valueOf(solicitud.getCliente().getCc());
            datos[i][2] = solicitud.getUbicacion();
            datos[i][3] = solicitud.getEstadoSolicitud().name();
            datos[i][4] = solicitud.getNivelPrioridad().name();
            datos[i][5] = String.valueOf(solicitud.getPuntajePrioridad());

            i++;
            actual = actual.getSiguiente();
        }

        return datos;
    }

    /**
     * Prepara los registros de solicitudes pendientes.
     * @return matriz con identificador, cédula, ubicación, prioridad y estado.
     */
    public String[][] obtenerSolicitudesPendientes() {
        ListaEnlazada<SolicitudAsistencia> lista = controladorModelo.obtenerSolicitudesPendientes();

        String[][] datos = new String[lista.getTamanio()][5];

        Nodo<SolicitudAsistencia> actual = lista.getCabeza();
        int i = 0;

        while (actual != null) {
            SolicitudAsistencia solicitud = actual.getDato();

            datos[i][0] = String.valueOf(solicitud.getIdSolicitud());
            datos[i][1] = String.valueOf(solicitud.getCliente().getCc());
            datos[i][2] = solicitud.getUbicacion();
            datos[i][3] = solicitud.getNivelPrioridad().name();
            datos[i][4] = solicitud.getEstadoSolicitud().name();

            i++;
            actual = actual.getSiguiente();
        }

        return datos;
    }
    
    /**
     * Prepara los registros de solicitudes en atención.
     * @return matriz con identificador, cédula, ubicación, prioridad, estado y código del maletín.
     */
    public String[][] obtenerSolicitudesAtendidas() {
        ListaEnlazada<SolicitudAsistencia> lista =controladorModelo.obtenerSolicitudesAtendidas();
        String[][] datos = new String[lista.getTamanio()][6];

        Nodo<SolicitudAsistencia> actual = lista.getCabeza();

        int i = 0;

        while (actual != null) {
            SolicitudAsistencia solicitud = actual.getDato();

            datos[i][0] = String.valueOf(solicitud.getIdSolicitud());
            datos[i][1] = String.valueOf(solicitud.getCliente().getCc());
            datos[i][2] = solicitud.getUbicacion();
            datos[i][3] = solicitud.getNivelPrioridad().name();
            datos[i][4] = solicitud.getEstadoSolicitud().name();
            datos[i][5] = String.valueOf(solicitud.getMaletinAsignado().getCodigoMaletin());

            i++;
            actual = actual.getSiguiente();
        }

        return datos;
    }

    /**
     * Busca la solicitud y los recursos por sus identificadores y delega la asignación manual de la solicitud seleccionada.
     * @param idSolicitud identificador de la solicitud en formato de texto.
     * @param uuidUnidad UUID de la unidad en formato de texto.
     * @param idTecnico identificador del técnico.
     * @return {@code true} si se asigna; {@code false} si no procede.
     */
    public boolean asignarSolicitudDesdeVista( String idSolicitud, String uuidUnidad, String idTecnico) {
        try {
            SolicitudAsistencia solicitud =controladorModelo.buscarSolicitudPorId(Integer.parseInt(idSolicitud));
            UnidadMovil unidad = controladorModelo.buscarUnidadPorUUID(uuidUnidad);
            Tecnico tecnico = controladorModelo.buscarTecnicoPorId(idTecnico);
            if (solicitud == null || unidad == null || tecnico == null) {
                return false;
            }

            return controladorModelo.asignarSolicitud(solicitud, unidad, tecnico);

        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Busca los recursos y delega la asignación de la siguiente solicitud según la prioridad global.
     * @param uuidUnidad UUID de la unidad en formato de texto.
     * @param idTecnico identificador del técnico.
     * @return {@code true} si se asigna; {@code false} si no procede.
     */
    public boolean asignarSiguienteSolicitudDesdeVista( String uuidUnidad,String idTecnico) {

        try {
            UnidadMovil unidad =controladorModelo.buscarUnidadPorUUID(uuidUnidad);
            Tecnico tecnico = controladorModelo.buscarTecnicoPorId(idTecnico);
            if (unidad == null || tecnico == null) {
                return false;
            }
            return controladorModelo.asignarSiguienteSolicitud(unidad, tecnico);

        } catch (Exception e) {
            return false;
        }
    }
    

    /**
     * Convierte las condiciones seleccionadas y delega la actualización del triage de una solicitud pendiente.
     * @param idSolicitud identificador de la solicitud en formato de texto.
     * @param congestion nombre de la constante correspondiente a nivel de congestión vial.
     * @param riesgo nombre de la constante correspondiente a nivel de riesgo.
     * @param gravedad nombre de la constante correspondiente a gravedad de la avería.
     * @return {@code true} si se actualiza; {@code false} si no procede.
     */
    public boolean actualizarPrioridadDesdeVista( String idSolicitud, String congestion, String riesgo, String gravedad) {
        try {
            SolicitudAsistencia solicitud =  controladorModelo.buscarSolicitudPorId( Integer.parseInt(idSolicitud) );
            if (solicitud == null) {
                return false;
            }

            SolicitudAsistencia.CongestionVial nuevaCongestion =SolicitudAsistencia. CongestionVial.valueOf(congestion);
            SolicitudAsistencia.NivelRiesgo nuevoRiesgo = SolicitudAsistencia.NivelRiesgo.valueOf(riesgo);
            SolicitudAsistencia.GravedadAveria nuevaGravedad = SolicitudAsistencia.GravedadAveria.valueOf(gravedad);

            return controladorModelo.actualizarPrioridad( solicitud, nuevaCongestion, nuevoRiesgo, nuevaGravedad);

        } catch (IllegalArgumentException e) {
            return false;
        }
    }
    
    /**
     * Consulta las condiciones actuales de una solicitud por su identificador.
     * @param idSolicitud identificador de la solicitud en formato de texto.
     * @return arreglo con los nombres de congestión, riesgo y gravedad, en ese orden; {@code null} si no existe o el identificador es inválido.
     */
    public String[] obtenerCondicionesSolicitud(String idSolicitud) {

        try {
            SolicitudAsistencia solicitud = controladorModelo.buscarSolicitudPorId(Integer.parseInt(idSolicitud)  );
            if (solicitud == null) {
                return null;
            }

            return new String[]{
                solicitud.getCongestionVial().name(),
                solicitud.getNivelRiesgo().name(),
                solicitud.getGravedadAveria().name()
            };

        } catch (IllegalArgumentException e) {
            return null;
        }
    }
    
    /**
     * Filtra las solicitudes por fecha de solución del día actual.
     * @return matriz con identificador, cédula, ubicación y fecha de solución.
     */
    public String[][] obtenerDatosSolicitudesSolucionadasHoy() {
        ListaEnlazada<SolicitudAsistencia> lista = controladorModelo.getSolicitudes();
        String[][] temporal = new String[lista.getTamanio()][4];

        Nodo<SolicitudAsistencia> actual = lista.getCabeza();
        int cantidad = 0;
        LocalDate hoy = LocalDate.now();

        while (actual != null) {
            SolicitudAsistencia solicitud = actual.getDato();
            if (solicitud.getFechaSolucion() != null && solicitud.getFechaSolucion().toLocalDate().equals(hoy)) {

                temporal[cantidad][0] = String.valueOf(solicitud.getIdSolicitud());
                temporal[cantidad][1] = String.valueOf(solicitud.getCliente().getCc());
                temporal[cantidad][2] = solicitud.getUbicacion();
                temporal[cantidad][3] = solicitud.getFechaSolucion().toString();

                cantidad++;
            }

            actual = actual.getSiguiente();
        }

        String[][] resultado = new String[cantidad][4];

        for (int i = 0; i < cantidad; i++) {
            for (int j = 0; j < 4; j++) {
                resultado[i][j] = temporal[i][j];
            }
        }

        return resultado;
    }
    
	/**
	 * Delega la eliminación del registro de cliente identificado en la vista.
	 * @param cc cédula del cliente en formato de texto.
	 * @return {@code true} si se elimina; {@code false} si la operación es rechazada.
	 */
	public boolean eliminarClienteDesdeVista(String cc) {
	    try {
	        return controladorModelo.eliminarCliente(Integer.parseInt(cc));
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	/**
	 * Delega la eliminación del registro de técnico identificado en la vista.
	 * @param idTecnico identificador del técnico.
	 * @return {@code true} si se elimina; {@code false} si la operación es rechazada.
	 */
	public boolean eliminarTecnicoDesdeVista(String idTecnico) {
	    try {
	        return controladorModelo.eliminarTecnico(idTecnico);
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	/**
	 * Delega la eliminación del registro de unidad identificado en la vista.
	 * @param uuid representación textual del UUID de la unidad.
	 * @return {@code true} si se elimina; {@code false} si la operación es rechazada.
	 */
	public boolean eliminarUnidadDesdeVista(String uuid) {
	    try {
	        return controladorModelo.eliminarUnidad(uuid);
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	/**
	 * Delega la eliminación del registro de solicitud identificado en la vista.
	 * @param idSolicitud identificador de la solicitud en formato de texto.
	 * @return {@code true} si se elimina; {@code false} si la operación es rechazada.
	 */
	public boolean eliminarSolicitudDesdeVista(String idSolicitud) {
	    try {
	        return controladorModelo.eliminarSolicitud(Integer.parseInt(idSolicitud));
	    } catch (Exception e) {
	        return false;
	    }
	}
	
    /**
     * Proporciona los resultados permitidos para finalizar una auditoría.
     * @return arreglo con REVISADO y DESCARTADO.
     */
    public String[] obtenerEstadosAuditoriaMaletin() {
        return new String[]{
            MaletinRepuesto.Auditoria.REVISADO.name(),
            MaletinRepuesto.Auditoria.DESCARTADO.name()
        };
    }

    /**
     * Busca la solicitud y delega su finalización y el despacho del repuesto.
     * @param idSolicitud identificador de la solicitud en formato de texto.
     * @return {@code true} si se finaliza; {@code false} si no procede.
     */
    public boolean solucionarSolicitudDesdeVista(String idSolicitud) {
        try {
            SolicitudAsistencia solicitud = controladorModelo.buscarSolicitudPorId(Integer.parseInt(idSolicitud));
            if (solicitud == null) {
                return false;
            }
            return controladorModelo.solucionarSolicitud(solicitud);
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Convierte el resultado de auditoría y delega la revisión del maletín situado en el tope de la pila.
     * @param estadoAuditoria nombre de la constante del resultado de auditoría.
     * @return {@code true} si se audita; {@code false} si no procede.
     */
    public boolean auditarSiguienteMaletinDesdeVista(String estadoAuditoria) {
        try {
            if (estadoAuditoria == null) {
                return false;
            }
            MaletinRepuesto auditado = controladorModelo.auditarSiguienteMaletin(
                MaletinRepuesto.Auditoria.valueOf(estadoAuditoria)
            );
            return auditado != null;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Lee los maletines del tope al fondo y restaura la pila original.
     * @return matriz con código de maletín, identificador de solicitud, categoría registrada, técnico registrado y estado.
     */
    public String[][] obtenerDatosMaletinesEnAuditoria() {
        Pila<MaletinRepuesto> original = controladorModelo.getPilaAuditoriaMaletines();
        Pila<MaletinRepuesto> auxiliar = new Pila<>();
        String[][] datos = new String[original.getTamanio()][5];

        int i = 0;
        while (!original.estaVacia()) {
            MaletinRepuesto maletin = original.pop();
            datos[i][0] = String.valueOf(maletin.getCodigoMaletin());
            datos[i][1] = String.valueOf(maletin.getIdSolicitud());
            datos[i][2] = maletin.getCategoriaRegistrada();
            datos[i][3] = maletin.getNombreTecnicoRegistrado();
            datos[i][4] = maletin.getAuditoria().name();
            i++;
            auxiliar.push(maletin);
        }

        while (!auxiliar.estaVacia()) {
            original.push(auxiliar.pop());
        }

        return datos;
    }
    
    /**
     * Prepara el historial de maletines ya auditados.
     * @return matriz con código de maletín, identificador de solicitud, categoría registrada, técnico registrado y estado.
     */
    public String[][] obtenerDatosMaletinesAuditados() {
        ListaEnlazada<MaletinRepuesto> lista = controladorModelo.getMaletinesAuditados();
        String[][] datos = new String[lista.getTamanio()][5];

        Nodo<MaletinRepuesto> actual = lista.getCabeza();
        int i = 0;

        while (actual != null) {
            MaletinRepuesto maletin = actual.getDato();

            datos[i][0] = String.valueOf(maletin.getCodigoMaletin());
            datos[i][1] = String.valueOf(maletin.getIdSolicitud());
            datos[i][2] = maletin.getCategoriaRegistrada();
            datos[i][3] = maletin.getNombreTecnicoRegistrado();
            datos[i][4] = maletin.getAuditoria().name();

            i++;
            actual = actual.getSiguiente();
        }

        return datos;
    }
    
    /**
     * Solicita el registro de un nuevo código de maletín disponible.
     * @return código asignado al maletín.
     */
    public int registrarMaletinDesdeVista() {
        return controladorModelo.registrarMaletin();
    }

    /**
     * Comprueba si existe al menos un código de maletín disponible.
     * @return {@code true} si la pila correspondiente no está vacía.
     */
    public boolean hayMaletinesDisponibles() {
        return controladorModelo.hayMaletinesDisponibles();
    }

    /**
     * Lee los códigos disponibles del tope al fondo sin alterar el orden final de la pila.
     * @return matriz con código y estado DISPONIBLE.
     */
    public String[][] obtenerDatosMaletinesDisponibles() {
        Pila<Integer> original = controladorModelo.getMaletinesDisponibles();
        Pila<Integer> auxiliar = new Pila<>();
        String[][] datos = new String[original.getTamanio()][2];
        int i = 0;
        while (!original.estaVacia()) {
            Integer codigo = original.pop();
            datos[i][0] = String.valueOf(codigo);
            datos[i][1] = "DISPONIBLE";
            i++;
            auxiliar.push(codigo);
        }
        while (!auxiliar.estaVacia()) {
            original.push(auxiliar.pop());
        }
        return datos;
    }

    /**
     * Recorre las solicitudes solucionadas con repuesto y maletín asociados.
     * @return matriz con código y nombre del repuesto, identificador de solicitud y código de maletín.
     */
    public String[][] obtenerDatosRepuestosDespachados() {
        ListaEnlazada<SolicitudAsistencia> lista = controladorModelo.getSolicitudes();
        Nodo<SolicitudAsistencia> actual = lista.getCabeza();
        int cantidad = 0;
        while (actual != null) {
            SolicitudAsistencia solicitud = actual.getDato();
            if (solicitud.getEstadoSolicitud() == SolicitudAsistencia.EstadoSolicitud.SOLUCIONADA && solicitud.getRepuestoDespachado() != null 
            		&& solicitud.getMaletinAsignado() != null) {
                cantidad++;
            }
            actual = actual.getSiguiente();
        }
        String[][] datos = new String[cantidad][4];
        actual = lista.getCabeza();
        int i = 0;
        while (actual != null) {
            SolicitudAsistencia solicitud = actual.getDato();
            Repuesto repuesto = solicitud.getRepuestoDespachado();
            MaletinRepuesto maletin = solicitud.getMaletinAsignado();
            if (solicitud.getEstadoSolicitud() == SolicitudAsistencia.EstadoSolicitud.SOLUCIONADA
                    && repuesto != null && maletin != null) {
                datos[i][0] = String.valueOf(repuesto.getCodigo());
                datos[i][1] = repuesto.getNombre();
                datos[i][2] = String.valueOf(solicitud.getIdSolicitud());
                datos[i][3] = String.valueOf(maletin.getCodigoMaletin());
                i++;
            }
            actual = actual.getSiguiente();
        }
        return datos;
    }

    /**
     * Delega la preparación de un repuesto en la pila de inventario.
     * @param nombre nombre que se desea registrar.
     * @return {@code true} si se prepara; {@code false} si el nombre es inválido.
     */
    public boolean prepararRepuestoDesdeVista(String nombre) {
        return controladorModelo.prepararRepuesto(nombre);
    }

    /**
     * Comprueba si existe al menos un repuesto preparado.
     * @return {@code true} si la pila correspondiente no está vacía.
     */
    public boolean hayRepuestosDisponibles() {
        return controladorModelo.hayRepuestosDisponibles();
    }

    /**
     * Lee los repuestos preparados del tope al fondo y restaura la pila.
     * @return matriz con código y nombre del repuesto.
     */
    public String[][] obtenerDatosRepuestos() {
        Pila<Repuesto> original = controladorModelo.getPilaRepuestos();
        Pila<Repuesto> auxiliar = new Pila<>();
        String[][] datos = new String[original.getTamanio()][2];

        int i = 0;
        while (!original.estaVacia()) {
            Repuesto repuesto = original.pop();
            datos[i][0] = String.valueOf(repuesto.getCodigo());
            datos[i][1] = repuesto.getNombre();
            i++;
            auxiliar.push(repuesto);
        }
        while (!auxiliar.estaVacia()) {
            original.push(auxiliar.pop());
        }
        return datos;
    }


    /**
     * Solicita revertir la acción más reciente.
     * @return {@code true} si se revierte; {@code false} si no hay una acción reversible.
     */
    public boolean deshacerUltimaAccionDesdeVista() {
        return controladorModelo.deshacerUltimaAccion();
    }

    /**
     * Consulta el historial sin consumir las acciones de la pila.
     * @return descripciones desde la acción más reciente hasta la más antigua.
     */
    public String[] obtenerHistorialDeshacer() {
        return controladorModelo.obtenerHistorialDeshacer();
    }

    /**
     * Busca una unidad por UUID y delega el cambio de estado operativo.
     * @param uuid representación textual del UUID de la unidad.
     * @param estado nombre de la constante del estado correspondiente.
     * @return {@code true} si el cambio se acepta; {@code false} si se rechaza.
     */
    public boolean actualizarEstadoUnidadDesdeVista(String uuid, String estado) {
        try {
            UnidadMovil unidad = controladorModelo.buscarUnidadPorUUID(uuid);
            return controladorModelo.actualizarEstadoUnidad(unidad, UnidadMovil.EstadoOperativo.valueOf(estado));
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Exporta las solicitudes solucionadas en la fecha local actual.
     * @param archivo archivo CSV de destino.
     * @return cantidad de solicitudes exportadas.
     * @throws java.io.IOException si ocurre un error de escritura del archivo.
     */
    public int exportarCSV(java.io.File archivo) throws java.io.IOException {
        return ReporteCSV.exportar(archivo, controladorModelo.getSolicitudes(), LocalDate.now());
    }

}