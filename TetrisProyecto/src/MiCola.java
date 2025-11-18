
/**
 * Implementación manual de Cola (Queue) - FIFO (First In First Out)
 * Estructura de datos: el primero en entrar es el primero en salir
 */
class MiCola<T> {
    private Nodo<T> frente;
    private Nodo<T> fin;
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
    public MiCola() {
        this.frente = null;
        this.fin = null;
        this.tamaño = 0;
    }
    
    /**
     * Encola (enqueue/offer) un elemento al final
     */
    public void encolar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);
        
        if (estaVacia()) {
            frente = nuevoNodo;
            fin = nuevoNodo;
        } else {
            fin.siguiente = nuevoNodo;
            fin = nuevoNodo;
        }
        tamaño++;
    }
    
    /**
     * Desencola (dequeue/poll) el elemento del frente
     */
    public T desencolar() {
        if (estaVacia()) {
            throw new RuntimeException("La cola está vacía");
        }
        
        T dato = frente.dato;
        frente = frente.siguiente;
        
        if (frente == null) {
            fin = null;
        }
        
        tamaño--;
        return dato;
    }
    
    /**
     * Observa (peek) el elemento del frente sin eliminarlo
     */
    public T verFrente() {
        if (estaVacia()) {
            throw new RuntimeException("La cola está vacía");
        }
        return frente.dato;
    }
    
    /**
     * Verifica si la cola está vacía
     */
    public boolean estaVacia() {
        return frente == null;
    }
    
    /**
     * Retorna el tamaño de la cola
     */
    public int tamaño() {
        return tamaño;
    }
    
    /**
     * Limpia toda la cola
     */
    public void limpiar() {
        frente = null;
        fin = null;
        tamaño = 0;
    }
}