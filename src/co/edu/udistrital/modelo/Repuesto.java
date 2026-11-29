package co.edu.udistrital.modelo;

public class Repuesto {

    private final int codigo;
    private final String nombre;

    public Repuesto(int codigo, String nombre) {
        if (codigo <= 0 || nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Datos del repuesto inválidos");
        }
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }
}