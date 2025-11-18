import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

/**
 * Clase principal del juego Tetris
 * Implementa el juego completo con estructuras de datos manuales
 */
public class TetrisGame extends JPanel implements ActionListener {
    // Constantes del juego
    private static final int BOARD_WIDTH = 10;
    private static final int BOARD_HEIGHT = 20;
    private static final int BLOCK_SIZE = 30;
    private static final int GAME_SPEED = 500;
    
    // Estructuras de datos MANUALES
    private int[][] board;
    private MiListaEnlazada<Integer> lineasCompletas; // Lista enlazada manual
    private MiPila<Pieza> historialPiezas; // Pila manual
    private MiCola<Pieza> proximasPiezas; // Cola manual
    private MiArbolBST<Record> tableroRecords; // Árbol BST manual
    
    // Variables del juego
    private Pieza piezaActual;
    private Timer timer;
    private int puntuacion;
    private int nivel;
    private int lineasEliminadas;
    private boolean juegoTerminado;
    private Random random;
    
    /**
     * Constructor del juego
     */
    public TetrisGame() {
        // Inicializar estructuras de datos MANUALES
        board = new int[BOARD_HEIGHT][BOARD_WIDTH];
        lineasCompletas = new MiListaEnlazada<>();
        historialPiezas = new MiPila<>();
        proximasPiezas = new MiCola<>();
        tableroRecords = new MiArbolBST<>();
        
        // Variables iniciales
        puntuacion = 0;
        nivel = 1;
        lineasEliminadas = 0;
        juegoTerminado = false;
        random = new Random();
        
        // Generar piezas iniciales usando la cola manual
        generarProximasPiezas(3);
        piezaActual = proximasPiezas.desencolar();
        
        // Configurar panel
        setPreferredSize(new Dimension(BOARD_WIDTH * BLOCK_SIZE + 200, 
                                       BOARD_HEIGHT * BLOCK_SIZE));
        setBackground(Color.BLACK);
        setFocusable(true);
        
        // Agregar controles
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                manejarTecla(e.getKeyCode());
            }
        });
        
        // Iniciar timer
        timer = new Timer(GAME_SPEED, this);
        timer.start();
    }
    
    /**
     * Genera próximas piezas usando la Cola manual
     */
    private void generarProximasPiezas(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            proximasPiezas.encolar(new Pieza(random.nextInt(7)));
        }
    }
    
    /**
     * Maneja las teclas presionadas
     */
    private void manejarTecla(int codigoTecla) {
        if (juegoTerminado) {
            if (codigoTecla == KeyEvent.VK_R) {
                reiniciarJuego();
            }
            return;
        }
        
        switch (codigoTecla) {
            case KeyEvent.VK_LEFT:
                moverPieza(-1, 0);
                break;
            case KeyEvent.VK_RIGHT:
                moverPieza(1, 0);
                break;
            case KeyEvent.VK_DOWN:
                moverPieza(0, 1);
                break;
            case KeyEvent.VK_UP:
                rotarPieza();
                break;
            case KeyEvent.VK_SPACE:
                caerRapido();
                break;
        }
        repaint();
    }
    
    /**
     * Mueve la pieza actual
     */
    private void moverPieza(int dx, int dy) {
        piezaActual.x += dx;
        piezaActual.y += dy;
        
        if (verificarColision()) {
            piezaActual.x -= dx;
            piezaActual.y -= dy;
            
            if (dy > 0) {
                fijarPieza();
            }
        }
    }
    
    /**
     * Rota la pieza actual
     */
    private void rotarPieza() {
        piezaActual.rotar();
        if (verificarColision()) {
            piezaActual.rotarAtras();
        }
    }
    
    /**
     * Deja caer la pieza instantáneamente
     */
    private void caerRapido() {
        while (!verificarColision()) {
            piezaActual.y++;
        }
        piezaActual.y--;
        fijarPieza();
    }
    
    /**
     * Verifica colisiones de la pieza actual
     */
    private boolean verificarColision() {
        int[][] forma = piezaActual.obtenerForma();
        
        for (int fila = 0; fila < forma.length; fila++) {
            for (int col = 0; col < forma[fila].length; col++) {
                if (forma[fila][col] != 0) {
                    int tableroX = piezaActual.x + col;
                    int tableroY = piezaActual.y + fila;
                    
                    if (tableroX < 0 || tableroX >= BOARD_WIDTH || 
                        tableroY >= BOARD_HEIGHT) {
                        return true;
                    }
                    
                    if (tableroY >= 0 && board[tableroY][tableroX] != 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Fija la pieza actual en el tablero
     */
    private void fijarPieza() {
        int[][] forma = piezaActual.obtenerForma();
        
        // Agregar pieza al historial usando la PILA manual
        historialPiezas.apilar(new Pieza(piezaActual));
        
        // Fijar pieza en el tablero
        for (int fila = 0; fila < forma.length; fila++) {
            for (int col = 0; col < forma[fila].length; col++) {
                if (forma[fila][col] != 0) {
                    int tableroX = piezaActual.x + col;
                    int tableroY = piezaActual.y + fila;
                    
                    if (tableroY >= 0) {
                        board[tableroY][tableroX] = piezaActual.tipo + 1;
                    }
                }
            }
        }
        
        // Verificar líneas completas usando LISTA ENLAZADA manual
        verificarLineasCompletas();
        
        // Generar nueva pieza de la COLA manual
        piezaActual = proximasPiezas.desencolar();
        generarProximasPiezas(1);
        
        // Verificar game over
        if (verificarColision()) {
            juegoTerminado = true;
            timer.stop();
            
            // Guardar récord en el ÁRBOL BST manual
            String fecha = java.time.LocalDate.now().toString();
            Record nuevoRecord = new Record("Jugador", puntuacion, nivel, fecha);
            tableroRecords.insertar(nuevoRecord);
        }
    }
    
    /**
     * Verifica y elimina líneas completas usando LISTA ENLAZADA manual
     */
    private void verificarLineasCompletas() {
        lineasCompletas.limpiar();
        
        // Identificar líneas completas
        for (int fila = 0; fila < BOARD_HEIGHT; fila++) {
            boolean completa = true;
            for (int col = 0; col < BOARD_WIDTH; col++) {
                if (board[fila][col] == 0) {
                    completa = false;
                    break;
                }
            }
            if (completa) {
                lineasCompletas.agregar(fila);
            }
        }
        
        // Eliminar líneas completas
        if (!lineasCompletas.estaVacia()) {
            // Ordenar en orden descendente usando nuestra lista
            lineasCompletas.ordenar(true);
            
            for (int i = 0; i < lineasCompletas.tamaño(); i++) {
                int fila = lineasCompletas.obtener(i);
                
                // Mover todas las líneas superiores hacia abajo
                for (int r = fila; r > 0; r--) {
                    for (int col = 0; col < BOARD_WIDTH; col++) {
                        board[r][col] = board[r - 1][col];
                    }
                }
                
                // Limpiar línea superior
                for (int col = 0; col < BOARD_WIDTH; col++) {
                    board[0][col] = 0;
                }
            }
            
            // Actualizar puntuación
            int lineas = lineasCompletas.tamaño();
            lineasEliminadas += lineas;
            puntuacion += lineas * 100 * nivel;
            nivel = 1 + (lineasEliminadas / 10);
            
            // Aumentar velocidad
            int nuevoDelay = Math.max(100, GAME_SPEED - (nivel - 1) * 50);
            timer.setDelay(nuevoDelay);
        }
    }
    
    /**
     * Reinicia el juego
     */
    private void reiniciarJuego() {
        // Limpiar tablero
        board = new int[BOARD_HEIGHT][BOARD_WIDTH];
        
        // Reiniciar estructuras
        lineasCompletas.limpiar();
        historialPiezas.limpiar();
        proximasPiezas.limpiar();
        
        // Reiniciar variables
        puntuacion = 0;
        nivel = 1;
        lineasEliminadas = 0;
        juegoTerminado = false;
        
        // Generar nuevas piezas
        generarProximasPiezas(3);
        piezaActual = proximasPiezas.desencolar();
        
        // Reiniciar timer
        timer.setDelay(GAME_SPEED);
        timer.start();
        
        repaint();
    }
    
    /**
     * Actualiza el juego (llamado por el Timer)
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!juegoTerminado) {
            moverPieza(0, 1);
            repaint();
        }
    }
    
    /**
     * Dibuja el juego
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        dibujarTablero(g);
        dibujarPieza(g, piezaActual);
        dibujarInformacion(g);
        
        if (juegoTerminado) {
            dibujarGameOver(g);
        }
    }
    
    /**
     * Dibuja el tablero
     */
    private void dibujarTablero(Graphics g) {
        for (int fila = 0; fila < BOARD_HEIGHT; fila++) {
            for (int col = 0; col < BOARD_WIDTH; col++) {
                int x = col * BLOCK_SIZE;
                int y = fila * BLOCK_SIZE;
                
                if (board[fila][col] != 0) {
                    g.setColor(obtenerColorPorTipo(board[fila][col] - 1));
                    g.fillRect(x, y, BLOCK_SIZE, BLOCK_SIZE);
                }
                
                g.setColor(Color.DARK_GRAY);
                g.drawRect(x, y, BLOCK_SIZE, BLOCK_SIZE);
            }
        }
    }
    
    /**
     * Dibuja una pieza
     */
    private void dibujarPieza(Graphics g, Pieza pieza) {
        int[][] forma = pieza.obtenerForma();
        g.setColor(obtenerColorPorTipo(pieza.tipo));
        
        for (int fila = 0; fila < forma.length; fila++) {
            for (int col = 0; col < forma[fila].length; col++) {
                if (forma[fila][col] != 0) {
                    int x = (pieza.x + col) * BLOCK_SIZE;
                    int y = (pieza.y + fila) * BLOCK_SIZE;
                    g.fillRect(x, y, BLOCK_SIZE, BLOCK_SIZE);
                    g.setColor(Color.BLACK);
                    g.drawRect(x, y, BLOCK_SIZE, BLOCK_SIZE);
                    g.setColor(obtenerColorPorTipo(pieza.tipo));
                }
            }
        }
    }
    
    /**
     * Dibuja información del juego
     */
    private void dibujarInformacion(Graphics g) {
        int x = BOARD_WIDTH * BLOCK_SIZE + 20;
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        
        g.drawString("PUNTOS: " + puntuacion, x, 30);
        g.drawString("NIVEL: " + nivel, x, 60);
        g.drawString("LÍNEAS: " + lineasEliminadas, x, 90);
        
        // Dibujar siguiente pieza
        g.drawString("SIGUIENTE:", x, 130);
        if (!proximasPiezas.estaVacia()) {
            Pieza siguiente = proximasPiezas.verFrente();
            dibujarPiezaPequeña(g, siguiente, x, 150);
        }
        
        // Estadísticas de estructuras de datos
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("ESTRUCTURAS:", x, 250);
        g.drawString("Pila: " + historialPiezas.tamaño() + " piezas", x, 270);
        g.drawString("Cola: " + proximasPiezas.tamaño() + " próximas", x, 290);
        
        // Controles
        g.drawString("CONTROLES:", x, 330);
        g.drawString("← → Mover", x, 350);
        g.drawString("↑ Rotar", x, 370);
        g.drawString("↓ Bajar", x, 390);
        g.drawString("ESPACIO Caer", x, 410);
        g.drawString("R Reiniciar", x, 430);
    }
    
    /**
     * Dibuja una pieza pequeña
     */
    private void dibujarPiezaPequeña(Graphics g, Pieza pieza, int offsetX, int offsetY) {
        int[][] forma = pieza.obtenerForma();
        g.setColor(obtenerColorPorTipo(pieza.tipo));
        int bloqueChico = 15;
        
        for (int fila = 0; fila < forma.length; fila++) {
            for (int col = 0; col < forma[fila].length; col++) {
                if (forma[fila][col] != 0) {
                    g.fillRect(offsetX + col * bloqueChico, 
                             offsetY + fila * bloqueChico, 
                             bloqueChico, bloqueChico);
                }
            }
        }
    }
    
    /**
     * Dibuja pantalla de game over
     */
    private void dibujarGameOver(Graphics g) {
        g.setColor(new Color(0, 0, 0, 180));
        g.fillRect(0, 0, BOARD_WIDTH * BLOCK_SIZE, BOARD_HEIGHT * BLOCK_SIZE);
        
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        String msg = "GAME OVER";
        FontMetrics fm = g.getFontMetrics();
        int x = (BOARD_WIDTH * BLOCK_SIZE - fm.stringWidth(msg)) / 2;
        g.drawString(msg, x, BOARD_HEIGHT * BLOCK_SIZE / 2);
        
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        String scoreMsg = "Puntuación: " + puntuacion;
        x = (BOARD_WIDTH * BLOCK_SIZE - g.getFontMetrics().stringWidth(scoreMsg)) / 2;
        g.drawString(scoreMsg, x, BOARD_HEIGHT * BLOCK_SIZE / 2 + 40);
        
        g.setFont(new Font("Arial", Font.PLAIN, 16));
        String reiniciar = "Presiona R para reiniciar";
        x = (BOARD_WIDTH * BLOCK_SIZE - g.getFontMetrics().stringWidth(reiniciar)) / 2;
        g.drawString(reiniciar, x, BOARD_HEIGHT * BLOCK_SIZE / 2 + 70);
    }
    
    /**
     * Retorna el color según el tipo de pieza
     */
    private Color obtenerColorPorTipo(int tipo) {
        Color[] colores = {
            Color.CYAN, Color.BLUE, Color.ORANGE, Color.YELLOW,
            Color.GREEN, Color.MAGENTA, Color.RED
        };
        return colores[tipo % colores.length];
    }
    
    /**
     * Método main
     */
    public static void main(String[] args) {
        JFrame frame = new JFrame("Tetris - Estructuras de Datos Manuales");
        TetrisGame juego = new TetrisGame();
        
        frame.add(juego);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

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