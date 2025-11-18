
/**
 * Clase para almacenar récords de puntuación
 */
class Record implements Comparable<Record> {
    String nombreJugador;
    int puntuacion;
    int nivel;
    String fecha;
    
    public Record(String nombreJugador, int puntuacion, int nivel, String fecha) {
        this.nombreJugador = nombreJugador;
        this.puntuacion = puntuacion;
        this.nivel = nivel;
        this.fecha = fecha;
    }
    
    @Override
    public int compareTo(Record otro) {
        // Comparar por puntuación (mayor primero)
        return Integer.compare(otro.puntuacion, this.puntuacion);
    }
    
    @Override
    public String toString() {
        return nombreJugador + " - " + puntuacion + " pts (Nivel " + nivel + ")";
    }
}