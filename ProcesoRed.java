/*
 * Clase: ProcesoRed
 * Autor: Axel Antonio Xitumul Chen
 * Carnet: 25783
 * Descripción: Proceso que simula transferencia de datos en red.
 */

public class ProcesoRed extends Proceso {
    private int anchoBanda; // en Mbps

    public ProcesoRed(String nombre, int anchoBanda) {
        super(nombre);
        this.anchoBanda = anchoBanda;
    }

    public int getAnchoBanda() { return anchoBanda; }
    public void setAnchoBanda(int anchoBanda) { this.anchoBanda = anchoBanda; }

    @Override
    protected String ejecutar() {
        return "Red [PID=" + pid + ", Nombre=" + nombre + "] -> Transfiriendo datos a " + anchoBanda + " Mbps.";
    }

    @Override
    public String toString() {
        return "Red [PID=" + pid + ", Nombre=" + nombre + ", AnchoBanda=" + anchoBanda + "Mbps]";
    }
}
