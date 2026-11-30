package co.edu.udistrital.modelo;

/**
 * Representa una pieza de inventario mediante un código positivo y un nombre. Sus atributos se establecen al construir la instancia.
 */
public class Repuesto {

    private final int codigo;
    private final String nombre;

    /**
     * Crea un repuesto con código positivo y nombre no vacío.
     * @param codigo código del repuesto.
     * @param nombre nombre que se desea registrar.
     * @throws IllegalArgumentException si los datos no cumplen las validaciones del método.
     */
    public Repuesto(int codigo, String nombre) {
        if (codigo <= 0 || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Datos del repuesto inválidos");
        }
        this.codigo = codigo;
        this.nombre = nombre;
    }

    /**
     * Consulta código del repuesto.
     * @return código del repuesto.
     */
    public int getCodigo() {
        return codigo;
    }

    /**
     * Consulta nombre.
     * @return nombre.
     */
    public String getNombre() {
        return nombre;
    }
}