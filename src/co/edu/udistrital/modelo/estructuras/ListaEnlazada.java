
package co.edu.udistrital.modelo.estructuras;

/**
 * Lista simplemente enlazada genérica que permite agregar, buscar, eliminar e insertar elementos por posición, sin utilizar Java Collections.
 * @param <T> tipo de elemento almacenado
 */
public class ListaEnlazada<T> {

    private Nodo<T> cabeza;
    private int tamanio;

    /**
     * Inicializa una lista vacía.
     */
    public ListaEnlazada() {
        cabeza = null;
        tamanio = 0;
    }

    /**
     * Inserta un nodo al final de la lista.
     * @param dato elemento de tipo genérico.
     */
    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;

            while (actual.getSiguiente() != null) {
                actual = actual.getSiguiente();
            }

            actual.setSiguiente(nuevo);
        }

        tamanio++;
    }

    /**
     * Elimina la primera coincidencia mediante equals y actualiza el tamaño.
     * @param dato elemento de tipo genérico.
     * @return {@code true} si se elimina; {@code false} si no se encuentra.
     */
    public boolean eliminarElemento(T dato) {
        if (cabeza == null) {
            return false;
        }

        if (cabeza.getDato().equals(dato)) {
            cabeza = cabeza.getSiguiente();
            tamanio--;
            return true;
        }

        Nodo<T> actual = cabeza;

        while (actual.getSiguiente() != null && !actual.getSiguiente().getDato().equals(dato)) {
            actual = actual.getSiguiente();
        }

        if (actual.getSiguiente() != null) {
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
            tamanio--;
            return true;
        }

        return false;
    }

    /**
     * Recorre la lista y busca una coincidencia mediante equals.
     * @param dato elemento de tipo genérico.
     * @return {@code true} si encuentra el dato.
     */
    public boolean contiene(T dato) {
        Nodo<T> actual = cabeza;

        while (actual != null) {
            if (actual.getDato().equals(dato)) {
                return true;
            }

            actual = actual.getSiguiente();
        }

        return false;
    }

    /**
     * Comprueba si la lista no tiene nodos.
     * @return {@code true} si está vacía.
     */
    public boolean isVacia() {
        return cabeza == null;
    }

    /**
     * Consulta el número de elementos de la lista.
     * @return cantidad de elementos.
     */
    public int getTamanio() {
        return tamanio;
    }

    /**
     * Proporciona el primer nodo para recorrer la lista.
     * @return primer nodo o {@code null} si está vacía.
     */
    public Nodo<T> getCabeza() {
        return cabeza;
    }

    /**
     * Inserta un dato en una posición válida entre cero y el tamaño actual, inclusive.
     * @param posicion índice de inserción, comenzando en cero.
     * @param dato elemento de tipo genérico.
     * @return {@code true} si se inserta; {@code false} si la posición es inválida.
     */
    public boolean insertarEn(int posicion, T dato) {
        if (posicion < 0 || posicion > tamanio) {
            return false;
        }
        Nodo<T> nuevo = new Nodo<>(dato);
        if (posicion == 0) {
            nuevo.setSiguiente(cabeza);
            cabeza = nuevo;
        } else {
            Nodo<T> anterior = cabeza;
            for (int i = 1; i < posicion; i++) {
                anterior = anterior.getSiguiente();
            }
            nuevo.setSiguiente(anterior.getSiguiente());
            anterior.setSiguiente(nuevo);
        }
        tamanio++;
        return true;
    }

}
