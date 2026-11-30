
package co.edu.udistrital.modelo.estructuras;

/**
 * Cola genérica enlazada propia que implementa el orden FIFO (primero en entrar, primero en salir).
 * @param <T> tipo de elemento almacenado
 */
public class Cola<T> {

    private Nodo<T> frente;
    private Nodo<T> fondo;
    private int tamanio;

    /**
     * Inicializa una cola vacía.
     */
    public Cola() {
        this.frente = null;
        this.fondo = null;
        this.tamanio = 0;
    }

    /**
     * Agrega un nodo al fondo de la cola.
     * @param dato elemento de tipo genérico.
     */
    public void encolar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);

        if (estaVacia()) {
            this.frente = nuevoNodo;
            this.fondo = nuevoNodo;
        } else {
            this.fondo.setSiguiente(nuevoNodo);
            this.fondo = nuevoNodo;
        }

        tamanio++;
    }

    /**
     * Retira el elemento del frente y actualiza las referencias y el tamaño.
     * @return dato retirado o {@code null} si la cola está vacía.
     */
    public T desencolar() {
        if (estaVacia()) {
            return null;
        }

        T dato = this.frente.getDato();
        this.frente = this.frente.getSiguiente();

        if (this.frente == null) {
            this.fondo = null;
        }

        tamanio--;
        return dato;
    }

    /**
     * Consulta el dato del frente sin retirarlo.
     * @return dato del frente o {@code null} si la cola está vacía.
     */
    public T verFrente() {
        if (estaVacia()) {
            return null;
        }

        return this.frente.getDato();
    }

    /**
     * Comprueba si la cola no tiene nodos.
     * @return {@code true} si está vacía.
     */
    public boolean estaVacia() {
        return this.frente == null;
    }

    /**
     * Consulta el número de elementos en la cola.
     * @return cantidad de elementos.
     */
    public int getTamanio() {
        return tamanio;
    }
}
