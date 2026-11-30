package co.edu.udistrital.modelo.estructuras;

/**
 * Pila genérica enlazada propia que implementa el orden LIFO (último en entrar, primero en salir).
 * @param <T> tipo de elemento almacenado
 */
public class Pila<T> {
    private Nodo<T> tope;
    private int tamanio;

    /**
     * Inicializa una pila vacía.
     */
    public Pila() {
        this.tope = null;
    }

    /**
     * Agrega un nodo en el tope de la pila.
     * @param dato elemento de tipo genérico.
     */
    public void push(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);
        nuevoNodo.setSiguiente(this.tope);
        this.tope = nuevoNodo;
        tamanio++;
    }

    /**
     * Retira el nodo del tope y disminuye el tamaño.
     * @return dato retirado o {@code null} si está vacía.
     */
    public T pop() {
        if (estaVacia()) {
            return null;
        }
        T dato = this.tope.getDato();
        this.tope = this.tope.getSiguiente();
        tamanio--;
        return dato;
    }

    /**
     * Consulta el dato del tope sin retirarlo.
     * @return dato del tope o {@code null} si está vacía.
     */
    public T peek() {
        if (estaVacia()) {
            return null;
        }
        return this.tope.getDato();
    }

    /**
     * Comprueba si la pila no tiene nodos.
     * @return {@code true} si está vacía.
     */
    public boolean estaVacia() {
        return this.tope == null;
    }
    /**
     * Consulta el número de elementos de la pila.
     * @return cantidad de elementos.
     */
    public int getTamanio() {
        return tamanio;
    }
}