/**
 * Clase que representa una pieza de Tetris
 */
class Pieza {
    int x, y;
    int tipo;
    int rotacion;
    
    // Formas de las 7 piezas de Tetris
    private static final int[][][][] FORMAS = {
        // I
        {{{1,1,1,1}}, {{1},{1},{1},{1}}, {{1,1,1,1}}, {{1},{1},{1},{1}}},
        // J
        {{{1,0,0},{1,1,1}}, {{1,1},{1,0},{1,0}}, {{1,1,1},{0,0,1}}, {{0,1},{0,1},{1,1}}},
        // L
        {{{0,0,1},{1,1,1}}, {{1,0},{1,0},{1,1}}, {{1,1,1},{1,0,0}}, {{1,1},{0,1},{0,1}}},
        // O
        {{{1,1},{1,1}}, {{1,1},{1,1}}, {{1,1},{1,1}}, {{1,1},{1,1}}},
        // S
        {{{0,1,1},{1,1,0}}, {{1,0},{1,1},{0,1}}, {{0,1,1},{1,1,0}}, {{1,0},{1,1},{0,1}}},
        // T
        {{{0,1,0},{1,1,1}}, {{1,0},{1,1},{1,0}}, {{1,1,1},{0,1,0}}, {{0,1},{1,1},{0,1}}},
        // Z
        {{{1,1,0},{0,1,1}}, {{0,1},{1,1},{1,0}}, {{1,1,0},{0,1,1}}, {{0,1},{1,1},{1,0}}}
    };
    
    public Pieza(int tipo) {
        this.tipo = tipo;
        this.rotacion = 0;
        this.x = 3;
        this.y = 0;
    }
    
    public Pieza(Pieza otra) {
        this.tipo = otra.tipo;
        this.rotacion = otra.rotacion;
        this.x = otra.x;
        this.y = otra.y;
    }
    
    public int[][] obtenerForma() {
        return FORMAS[tipo][rotacion];
    }
    
    public void rotar() {
        rotacion = (rotacion + 1) % 4;
    }
    
    public void rotarAtras() {
        rotacion = (rotacion - 1 + 4) % 4;
    }
}