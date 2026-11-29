package co.edu.udistrital.modelo;

public class Deshacer {
    public interface Reversion {
        boolean revertir();
    }

    private final String descripcion;
    private final Reversion reversion;

    public Deshacer(String descripcion, Reversion reversion) {
        this.descripcion = descripcion;
        this.reversion = reversion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public boolean deshacer() {
        return reversion.revertir();
    }

}
