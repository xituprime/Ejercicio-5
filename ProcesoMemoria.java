/*
 * Clase: ProcesoMemoria
 * Autor: Axel Antonio Xitumul Chen
 * Carnet: 25783
 * Descripción: Proceso que simula uso de memoria RAM.
 */

public class ProcesoMemoria extends Proceso {
    private int memoriaRequerida; // en MB

    public ProcesoMemoria(String nombre, int memoriaRequerida) {
        super(nombre);
        this.memoriaRequerida = memoriaRequerida;
    }

    public int getMemoriaRequerida() { return memoriaRequerida; }
    public void setMemoriaRequerida(int memoriaRequerida) { this.memoriaRequerida = memoriaRequerida; }

    @Override
    protected String ejecutar() {
        return "Memoria [PID=" + pid + ", Nombre=" + nombre + "] -> Usando " + memoriaRequerida + " MB de RAM.";
    }

    @Override
    public String toString() {
        return "Memoria [PID=" + pid + ", Nombre=" + nombre + ", Memoria=" + memoriaRequerida + "MB]";
    }
}
