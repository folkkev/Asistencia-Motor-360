package co.edu.udistrital.modelo.estructuras;

/**
 * Nodo genérico que contiene un dato y una referencia al nodo siguiente de una estructura enlazada.
 * @param <T> tipo de elemento almacenado
 */
public class Nodo<T> {
	
private Nodo<T> siguiente;
private T Dato;

/**
 * Crea un nodo con el dato indicado y, si se proporciona, la referencia siguiente.
 * @param siguiente referencia al nodo siguiente, que puede ser nula.
 * @param dato elemento de tipo genérico.
 */
public Nodo(Nodo<T> siguiente, T dato) {
	this.siguiente = siguiente;
	this.Dato = dato;
}

/**
 * Crea un nodo con el dato indicado y, si se proporciona, la referencia siguiente.
 * @param dato elemento de tipo genérico.
 */
public Nodo(T dato) {
	this.siguiente = null;
	this.Dato = dato;
}


/**
 * Consulta la referencia al siguiente nodo.
 * @return nodo siguiente o {@code null} si no hay enlace.
 */
public Nodo<T> getSiguiente() {
	return siguiente;
}

/**
 * Actualiza la referencia al nodo siguiente.
 * @param siguiente referencia al nodo siguiente, que puede ser nula.
 */
public void setSiguiente(Nodo<T> siguiente) {
	this.siguiente = siguiente;
}

/**
 * Consulta el elemento almacenado.
 * @return dato del nodo.
 */
public T getDato() {
	return Dato;
}

/**
 * Reemplaza el elemento almacenado.
 * @param dato elemento de tipo genérico.
 */
public void setDato(T dato) {
	this.Dato = dato;
}



}
