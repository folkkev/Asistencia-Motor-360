package co.edu.udistrital.controlador;

import java.time.LocalDate;

import co.edu.udistrital.modelo.*;
import co.edu.udistrital.modelo.estructuras.*;

public class ControladorVista {

    private final ControlladorModelo controladorModelo;

    public ControladorVista(ControlladorModelo controladorModelo) {
        this.controladorModelo = controladorModelo;
    }

    public String[] obtenerTiposCliente() {
    		Cliente.TipoCliente[] tipos = Cliente.TipoCliente.values();
        String[] resultado = new String[tipos.length];

        for (int i = 0; i < tipos.length; i++) {
            resultado[i] = tipos[i].name();
        }

        return resultado;
    }

    public boolean registrarClienteDesdeVista(String cc, String nombre, String tipo, String telefono) {
        try {
            controladorModelo.registrarCliente( Integer.parseInt(cc), nombre, Cliente.TipoCliente.valueOf(tipo), Integer.parseInt(telefono));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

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

    public String[] obtenerEspecialidades() {
        Tecnico.Especialidad[] valores = Tecnico.Especialidad.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public String[] obtenerEstadosTecnico() {
    		Tecnico.EstadoVigente[] valores = Tecnico.EstadoVigente.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public boolean registrarTecnicoDesdeVista(String id, String nombre, String especialidad, String situacion, String sector, String estado) {

        try {
            controladorModelo.registrarTecnico( id, nombre, Tecnico.Especialidad.valueOf(especialidad), situacion, sector, Tecnico.EstadoVigente.valueOf(estado));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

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

    public String[] obtenerCategoriasUnidad() {
    		UnidadMovil.CategoriaUnidad[] valores = UnidadMovil.CategoriaUnidad.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public String[] obtenerEstadosOperativos() {
    		UnidadMovil.EstadoOperativo[] valores = UnidadMovil.EstadoOperativo.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public boolean registrarUnidadDesdeVista(String categoria, String estado, String zona) {
        try {
            controladorModelo.registrarUnidadMovil( UnidadMovil.CategoriaUnidad.valueOf(categoria), UnidadMovil.EstadoOperativo.valueOf(estado), zona);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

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

    public String[] obtenerCongestiones() {
    		SolicitudAsistencia.CongestionVial[] valores = SolicitudAsistencia.CongestionVial.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public String[] obtenerNivelesRiesgo() {
    		SolicitudAsistencia.NivelRiesgo[] valores = SolicitudAsistencia.NivelRiesgo.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public String[] obtenerGravedadesAveria() {
    		SolicitudAsistencia.GravedadAveria[] valores = SolicitudAsistencia.GravedadAveria.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public boolean crearSolicitudDesdeVista(
            String ccCliente,
            String ubicacion,
            String congestion,
            String riesgo,
            String gravedad) {

        try {
            Cliente cliente = controladorModelo.buscarClientePorCC(Integer.parseInt(ccCliente));
            if (cliente == null) {
                return false;
            }

            controladorModelo.crearSolicitud(cliente, ubicacion, SolicitudAsistencia.CongestionVial.valueOf(congestion), 
            		SolicitudAsistencia.NivelRiesgo.valueOf(riesgo), SolicitudAsistencia.GravedadAveria.valueOf(gravedad));

            return true;
        } catch (Exception e) {
            return false;
        }
    }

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

    public boolean asignarSolicitudDesdeVista(
            String idSolicitud,
            String uuidUnidad,
            String idTecnico) {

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

    public boolean asignarSiguienteSolicitudDesdeVista(
            String uuidUnidad,
            String idTecnico) {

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
    
	public boolean eliminarClienteDesdeVista(String cc) {
	    try {
	        return controladorModelo.eliminarCliente(Integer.parseInt(cc));
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	public boolean eliminarTecnicoDesdeVista(String idTecnico) {
	    try {
	        return controladorModelo.eliminarTecnico(idTecnico);
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	public boolean eliminarUnidadDesdeVista(String uuid) {
	    try {
	        return controladorModelo.eliminarUnidad(uuid);
	    } catch (Exception e) {
	        return false;
	    }
	}
	
	public boolean eliminarSolicitudDesdeVista(String idSolicitud) {
	    try {
	        return controladorModelo.eliminarSolicitud(Integer.parseInt(idSolicitud));
	    } catch (Exception e) {
	        return false;
	    }
	}
	
    public String[] obtenerEstadosAuditoriaMaletin() {
        return new String[]{
            MaletinRepuesto.Auditoria.REVISADO.name(),
            MaletinRepuesto.Auditoria.DESCARTADO.name()
        };
    }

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
    
    public int registrarMaletinDesdeVista() {
        return controladorModelo.registrarMaletin();
    }

    public boolean hayMaletinesDisponibles() {
        return controladorModelo.hayMaletinesDisponibles();
    }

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

    public String[][] obtenerDatosRepuestosDespachados() {
        ListaEnlazada<SolicitudAsistencia> lista = controladorModelo.getSolicitudes();
        Nodo<SolicitudAsistencia> actual = lista.getCabeza();
        int cantidad = 0;
        while (actual != null) {
            SolicitudAsistencia solicitud = actual.getDato();
            if (solicitud.getEstadoSolicitud() == SolicitudAsistencia.EstadoSolicitud.SOLUCIONADA
                    && solicitud.getRepuestoDespachado() != null && solicitud.getMaletinAsignado() != null) {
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

    public boolean prepararRepuestoDesdeVista(String nombre) {
        return controladorModelo.prepararRepuesto(nombre);
    }

    public boolean hayRepuestosDisponibles() {
        return controladorModelo.hayRepuestosDisponibles();
    }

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

<<<<<<< Updated upstream

    public boolean deshacerUltimaAccionDesdeVista() {
        return controladorModelo.deshacerUltimaAccion();
    }

    public String[] obtenerHistorialDeshacer() {
        return controladorModelo.obtenerHistorialDeshacer();
    }

    public boolean actualizarEstadoUnidadDesdeVista(String uuid, String estado) {
        try {
            UnidadMovil unidad = controladorModelo.buscarUnidadPorUUID(uuid);
            return controladorModelo.actualizarEstadoUnidad(unidad, UnidadMovil.EstadoOperativo.valueOf(estado));
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public int exportarCSV(java.io.File archivo) throws java.io.IOException {
        return ReporteCSV.exportar(archivo, controladorModelo.getSolicitudes(), LocalDate.now());
    }

=======
>>>>>>> Stashed changes
}