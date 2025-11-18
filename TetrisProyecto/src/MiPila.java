/**
 * Implementación manual de Pila (Stack) - LIFO (Last In First Out)
 * Estructura de datos: el último en entrar es el primero en salir
 */
class MiPila<T> {
    private Nodo<T> tope;
    private int tamaño;
    
    /**
     * Clase interna Nodo
     */
    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        
        Nodo(T dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }
    
    /**
     * Constructor
     */
    public MiPila() {
        this.tope = null;
        this.tamaño = 0;
    }
    
    /**
     * Apila (push) un elemento en el tope
     */
    public void apilar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);
        nuevoNodo.siguiente = tope;
        tope = nuevoNodo;
        tamaño++;
    }
    
    /**
     * Desapila (pop) el elemento del tope
     */
    public T desapilar() {
        if (estaVacia()) {
            throw new RuntimeException("La pila está vacía");
        }
        
        T dato = tope.dato;
        tope = tope.siguiente;
        tamaño--;
        return dato;
    }
    
    /**
     * Observa (peek) el elemento del tope sin eliminarlo
     */
    public T verTope() {
        if (estaVacia()) {
            throw new RuntimeException("La pila está vacía");
        }
        return tope.dato;
    }
    
    /**
     * Verifica si la pila está vacía
     */
    public boolean estaVacia() {
        return tope == null;
    }
    
    /**
     * Retorna el tamaño de la pila
     */
    public int tamaño() {
        return tamaño;
    }
    
    /**
     * Limpia toda la pila
     */
    public void limpiar() {
        tope = null;
        tamaño = 0;
    }
}