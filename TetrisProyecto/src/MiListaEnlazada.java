/**
 * Implementación manual de Lista Enlazada Simple
 * Estructura de datos: cada nodo apunta al siguiente
 */
class MiListaEnlazada<T> {
    private Nodo<T> cabeza;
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
    public MiListaEnlazada() {
        this.cabeza = null;
        this.tamaño = 0;
    }
    
    /**
     * Agrega un elemento al final de la lista
     */
    public void agregar(T dato) {
        Nodo<T> nuevoNodo = new Nodo<>(dato);
        
        if (cabeza == null) {
            cabeza = nuevoNodo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevoNodo;
        }
        tamaño++;
    }
    
    /**
     * Obtiene el elemento en la posición especificada
     */
    public T obtener(int indice) {
        if (indice < 0 || indice >= tamaño) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }
        
        Nodo<T> actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual.dato;
    }
    
    /**
     * Elimina el elemento en la posición especificada
     */
    public T eliminar(int indice) {
        if (indice < 0 || indice >= tamaño) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }
        
        T dato;
        if (indice == 0) {
            dato = cabeza.dato;
            cabeza = cabeza.siguiente;
        } else {
            Nodo<T> actual = cabeza;
            for (int i = 0; i < indice - 1; i++) {
                actual = actual.siguiente;
            }
            dato = actual.siguiente.dato;
            actual.siguiente = actual.siguiente.siguiente;
        }
        tamaño--;
        return dato;
    }
    
    /**
     * Limpia toda la lista
     */
    public void limpiar() {
        cabeza = null;
        tamaño = 0;
    }
    
    /**
     * Retorna el tamaño de la lista
     */
    public int tamaño() {
        return tamaño;
    }
    
    /**
     * Verifica si la lista está vacía
     */
    public boolean estaVacia() {
        return tamaño == 0;
    }
    
    /**
     * Ordena la lista (Bubble Sort)
     */
    public void ordenar(boolean descendente) {
        if (tamaño <= 1) return;
        
        boolean intercambio;
        do {
            intercambio = false;
            Nodo<T> actual = cabeza;
            
            while (actual.siguiente != null) {
                Comparable<T> valorActual = (Comparable<T>) actual.dato;
                int comparacion = valorActual.compareTo(actual.siguiente.dato);
                
                boolean debeIntercambiar = descendente ? comparacion < 0 : comparacion > 0;
                
                if (debeIntercambiar) {
                    T temp = actual.dato;
                    actual.dato = actual.siguiente.dato;
                    actual.siguiente.dato = temp;
                    intercambio = true;
                }
                actual = actual.siguiente;
            }
        } while (intercambio);
    }
}
