
package co.edu.udistrital.modelo;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDate;
import co.edu.udistrital.modelo.estructuras.ListaEnlazada;
import co.edu.udistrital.modelo.estructuras.Nodo;

/**
 * Genera un archivo CSV de las solicitudes solucionadas en una fecha dada, utilizando codificación UTF-8 con BOM y separador de punto y coma.
 */
public class ReporteCSV {

    /**
     * Escribe un encabezado y las solicitudes en estado SOLUCIONADA cuya fecha de solución coincide con la solicitada. Usa UTF-8 con BOM, punto y coma y campos entre comillas.
     * @param archivo archivo CSV de destino.
     * @param solicitudes lista de solicitudes que se examinarán.
     * @param fecha fecha de solución que se desea exportar.
     * @return cantidad de solicitudes escritas, sin contar el encabezado.
     * @throws IOException si ocurre un error de escritura del archivo.
     */
    public static int exportar(File archivo, ListaEnlazada<SolicitudAsistencia> solicitudes,
            LocalDate fecha) throws IOException {
        int cantidad = 0;
        try (BufferedWriter escritor = Files.newBufferedWriter(archivo.toPath(), StandardCharsets.UTF_8)) {
            escritor.write('\uFEFF');
            escritor.write("ID solicitud;Cédula cliente;Nombre cliente;Tipo cliente;Ubicación;Prioridad;Congestión;Riesgo;Gravedad;UUID unidad;Categoría unidad;ID técnico;Nombre técnico;Estado;Fecha de solución\r\n");
            Nodo<SolicitudAsistencia> actual = solicitudes.getCabeza();
            while (actual != null) {
                SolicitudAsistencia solicitud = actual.getDato();
                if (solitudValida(solicitud, fecha)) {
                    Cliente cliente = solicitud.getCliente();
                    UnidadMovil unidad = solicitud.getUnidadAsignada();
                    Tecnico tecnico = solicitud.getTecnicoAsignado();
                    String[] datos = {
                        String.valueOf(solicitud.getIdSolicitud()), String.valueOf(cliente.getCc()),
                        cliente.getNombre(), cliente.getTipoCliente().name(), solicitud.getUbicacion(),
                        solicitud.getNivelPrioridad().name(), solicitud.getCongestionVial().name(),
                        solicitud.getNivelRiesgo().name(), solicitud.getGravedadAveria().name(),
                        unidad.getUuid().toString(), unidad.getCategoria().name(),
                        tecnico.getIdTecnico(), tecnico.getNombre(), solicitud.getEstadoSolicitud().name(),
                        solicitud.getFechaSolucion().toString()
                    };
                    for (int i = 0; i < datos.length; i++) {
                        if (i > 0) {
                            escritor.write(';');
                        }
                        escritor.write(escapar(datos[i]));
                    }
                    escritor.write("\r\n");
                    cantidad++;
                }
                actual = actual.getSiguiente();
            }
        }
        return cantidad;
    }

    private static boolean solitudValida(SolicitudAsistencia solicitud, LocalDate fecha) {
        return solicitud.getEstadoSolicitud() == SolicitudAsistencia.EstadoSolicitud.SOLUCIONADA
                && solicitud.getFechaSolucion() != null
                && solicitud.getFechaSolucion().toLocalDate().equals(fecha);
    }

    private static String escapar(String dato) {
        return "\"" + dato.replace("\"", "\"\"") + "\"";
    }
}

