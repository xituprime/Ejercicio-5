/*
 * Clase: Main
 * Autor: Axel Antonio Xitumul Chen
 * Carnet: 25783
 * Descripción: Clase principal que inicia el programa y la interfaz.
 */

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Inicio de la aplicación con Swing (sin System.out.println)
        SwingUtilities.invokeLater(() -> {
            Controlador controlador = new Controlador();
            new Vista(controlador);
        });
    }
}
