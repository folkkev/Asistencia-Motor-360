
package co.edu.udistrital.modelo;

public class Cliente {

    private int cc;
    private String nombre;
    private TipoCliente tipoCliente;
    private long telefono;

    public enum TipoCliente {
        PARTICULAR(1),
        FLOTA(2),
        ASEGURADORA(3);

        private final int puntos;

        TipoCliente(int puntosBase) {
            this.puntos = puntosBase;
        }

        public int getPuntos() {
            return puntos;
        }
    }

    public Cliente(int cc, String nombre, TipoCliente tipoCliente, long telefono) {
        if (cc <= 0 || nombre == null || nombre.isBlank() || tipoCliente == null || telefono <= 0) {
            throw new IllegalArgumentException("Datos del cliente inválidos");
        }

        this.cc = cc;
        this.nombre = nombre;
        this.tipoCliente = tipoCliente;
        this.telefono = telefono;
    }

    public int getCc() {
        return cc;
    }

    public void setCc(int cc) {
        if (cc <= 0) {
            throw new IllegalArgumentException("La cédula debe ser válida");
        }
        this.cc = cc;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public TipoCliente getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(TipoCliente tipoCliente) {
        if (tipoCliente == null) {
            throw new IllegalArgumentException("El tipo de cliente no puede ser nulo");
        }
        this.tipoCliente = tipoCliente;
    }

    public long getTelefono() {
        return telefono;
    }

    public void setTelefono(long telefono) {
        if (telefono <= 0) {
            throw new IllegalArgumentException("El teléfono debe ser válido");
        }
        this.telefono = telefono;
    }
}
