/*
 * Clase: ProcesoCPU
 * Autor: Axel Antonio Xitumul Chen
 * Carnet: 25783
 * Descripción: Representa un proceso que usa mucho el procesador (CPU-bound).
 */

public class ProcesoCPU extends Proceso {
    private double usoCPU; // porcentaje de uso

    public ProcesoCPU(String nombre, double usoCPU) {
        super(nombre);
        this.usoCPU = usoCPU;
    }

    public double getUsoCPU() { return usoCPU; }
    public void setUsoCPU(double usoCPU) { this.usoCPU = usoCPU; }

    @Override
    protected String ejecutar() {
        // Aquí se simula el trabajo del proceso
        return "CPU [PID=" + pid + ", Nombre=" + nombre + "] -> Ejecutando tareas pesadas con " + usoCPU + "% de uso.";
    }

    @Override
    public String toString() {
        return "CPU [PID=" + pid + ", Nombre=" + nombre + ", UsoCPU=" + usoCPU + "%]";
    }
}
