
package co.edu.udistrital.controlador;

import java.time.LocalDate;
import co.edu.udistrital.modelo.Cliente;
import co.edu.udistrital.modelo.Tecnico;
import co.edu.udistrital.modelo.UnidadMovil;
import co.edu.udistrital.modelo.SolicitudAsistencia;
import co.edu.udistrital.modelo.Cliente.TipoCliente;
import co.edu.udistrital.modelo.Tecnico.Especialidad;
import co.edu.udistrital.modelo.Tecnico.EstadoVigente;
import co.edu.udistrital.modelo.UnidadMovil.CategoriaUnidad;
import co.edu.udistrital.modelo.UnidadMovil.EstadoOperativo;
import co.edu.udistrital.modelo.SolicitudAsistencia.CongestionVial;
import co.edu.udistrital.modelo.SolicitudAsistencia.NivelRiesgo;
import co.edu.udistrital.modelo.SolicitudAsistencia.GravedadAveria;
import co.edu.udistrital.modelo.estructuras.ListaEnlazada;
import co.edu.udistrital.modelo.estructuras.Nodo;
import co.edu.udistrital.modelo.estructuras.*;
import co.edu.udistrital.modelo.*;
import co.edu.udistrital.modelo.MaletinRepuesto.Auditoria;

public class ControladorVista {

    private final ControlladorModelo controladorModelo;

    public ControladorVista(ControlladorModelo controladorModelo) {
        this.controladorModelo = controladorModelo;
    }

    public String[] obtenerTiposCliente() {
        TipoCliente[] tipos = TipoCliente.values();
        String[] resultado = new String[tipos.length];

        for (int i = 0; i < tipos.length; i++) {
            resultado[i] = tipos[i].name();
        }

        return resultado;
    }

    public boolean registrarClienteDesdeVista(String cc, String nombre, String tipo, String telefono) {
        try {
            controladorModelo.registrarCliente( Integer.parseInt(cc), nombre, TipoCliente.valueOf(tipo), Integer.parseInt(telefono));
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
        Especialidad[] valores = Especialidad.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public String[] obtenerEstadosTecnico() {
        EstadoVigente[] valores = EstadoVigente.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public boolean registrarTecnicoDesdeVista(String id, String nombre, String especialidad, String situacion, String sector, String estado) {

        try {
            controladorModelo.registrarTecnico( id, nombre, Especialidad.valueOf(especialidad), situacion, sector, EstadoVigente.valueOf(estado));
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
        CategoriaUnidad[] valores = CategoriaUnidad.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public String[] obtenerEstadosOperativos() {
        EstadoOperativo[] valores = EstadoOperativo.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public boolean registrarUnidadDesdeVista(String categoria, String estado, String zona) {
        try {
            controladorModelo.registrarUnidadMovil( CategoriaUnidad.valueOf(categoria), EstadoOperativo.valueOf(estado), zona);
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
        CongestionVial[] valores = CongestionVial.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public String[] obtenerNivelesRiesgo() {
        NivelRiesgo[] valores = NivelRiesgo.values();
        String[] resultado = new String[valores.length];

        for (int i = 0; i < valores.length; i++) {
            resultado[i] = valores[i].name();
        }

        return resultado;
    }

    public String[] obtenerGravedadesAveria() {
        GravedadAveria[] valores = GravedadAveria.values();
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

            controladorModelo.crearSolicitud(cliente, ubicacion, CongestionVial.valueOf(congestion), NivelRiesgo.valueOf(riesgo), GravedadAveria.valueOf(gravedad));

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

            controladorModelo.asignarSolicitud(solicitud, unidad, tecnico);
            return true;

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
            controladorModelo.asignarSiguienteSolicitud(unidad, tecnico);
            return true;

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

            CongestionVial nuevaCongestion = CongestionVial.valueOf(congestion);
            NivelRiesgo nuevoRiesgo = NivelRiesgo.valueOf(riesgo);
            GravedadAveria nuevaGravedad = GravedadAveria.valueOf(gravedad);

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
            SolicitudAsistencia solicitud =
                    controladorModelo.buscarSolicitudPorId(Integer.parseInt(idSolicitud));
            return controladorModelo.solucionarSolicitud(solicitud);
        } catch (NumberFormatException e) {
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
            datos[i][2] = maletin.getUnidad().getCategoria().name();
            datos[i][3] = maletin.getTecnico().getNombre();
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
            datos[i][2] = maletin.getUnidad().getCategoria().name();
            datos[i][3] = maletin.getTecnico().getNombre();
            datos[i][4] = maletin.getAuditoria().name();

            i++;
            actual = actual.getSiguiente();
        }

        return datos;
    }
    
    public boolean prepararRepuestoDesdeVista(String nombre) {
        return controladorModelo.prepararRepuesto(nombre);
    }

    public boolean despacharRepuestoDesdeVista() {
        return controladorModelo.despacharRepuesto();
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

}
