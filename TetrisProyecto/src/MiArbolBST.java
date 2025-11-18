
/**
 * Implementación manual de Árbol Binario de Búsqueda (BST)
 * Estructura de datos jerárquica para almacenar récords ordenados
 */
class MiArbolBST<T extends Comparable<T>> {
    private NodoArbol<T> raiz;
    private int tamaño;
    
    /**
     * Clase interna NodoArbol
     */
    private static class NodoArbol<T> {
        T dato;
        NodoArbol<T> izquierdo;
        NodoArbol<T> derecho;
        
        NodoArbol(T dato) {
            this.dato = dato;
            this.izquierdo = null;
            this.derecho = null;
        }
    }
    
    /**
     * Constructor
     */
    public MiArbolBST() {
        this.raiz = null;
        this.tamaño = 0;
    }
    
    /**
     * Inserta un elemento en el árbol
     */
    public void insertar(T dato) {
        raiz = insertarRecursivo(raiz, dato);
        tamaño++;
    }
    
    private NodoArbol<T> insertarRecursivo(NodoArbol<T> nodo, T dato) {
        if (nodo == null) {
            return new NodoArbol<>(dato);
        }
        
        int comparacion = dato.compareTo(nodo.dato);
        
        if (comparacion < 0) {
            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato);
        } else if (comparacion > 0) {
            nodo.derecho = insertarRecursivo(nodo.derecho, dato);
        }
        
        return nodo;
    }
    
    /**
     * Busca un elemento en el árbol
     */
    public boolean buscar(T dato) {
        return buscarRecursivo(raiz, dato);
    }
    
    private boolean buscarRecursivo(NodoArbol<T> nodo, T dato) {
        if (nodo == null) {
            return false;
        }
        
        int comparacion = dato.compareTo(nodo.dato);
        
        if (comparacion == 0) {
            return true;
        } else if (comparacion < 0) {
            return buscarRecursivo(nodo.izquierdo, dato);
        } else {
            return buscarRecursivo(nodo.derecho, dato);
        }
    }
    
    /**
     * Recorrido en orden (inorder) - devuelve elementos ordenados
     */
    public MiListaEnlazada<T> recorridoEnOrden() {
        MiListaEnlazada<T> lista = new MiListaEnlazada<>();
        recorridoEnOrdenRecursivo(raiz, lista);
        return lista;
    }
    
    private void recorridoEnOrdenRecursivo(NodoArbol<T> nodo, MiListaEnlazada<T> lista) {
        if (nodo != null) {
            recorridoEnOrdenRecursivo(nodo.izquierdo, lista);
            lista.agregar(nodo.dato);
            recorridoEnOrdenRecursivo(nodo.derecho, lista);
        }
    }
    
    /**
     * Obtiene el tamaño del árbol
     */
    public int tamaño() {
        return tamaño;
    }
    
    /**
     * Verifica si el árbol está vacío
     */
    public boolean estaVacio() {
        return raiz == null;
    }
}