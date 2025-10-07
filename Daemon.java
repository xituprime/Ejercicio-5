/*
 * Clase: Daemon
 * Autor: Axel Antonio Xitumul Chen
 * Carnet: 25783
 * Descripción: Proceso que corre en segundo plano y brinda servicios.
 */

public class Daemon extends Proceso {
    private String servicio;

    public Daemon(String nombre, String servicio) {
        super(nombre);
        this.servicio = servicio;
    }

    public String getServicio() { return servicio; }
    public void setServicio(String servicio) { this.servicio = servicio; }

    @Override
    protected String ejecutar() {
        // Simula que el daemon está ejecutando una tarea constante
        return "Daemon [PID=" + pid + ", Nombre=" + nombre + "] -> Servicio activo: " + servicio + ".";
    }

    @Override
    public String toString() {
        return "Daemon [PID=" + pid + ", Nombre=" + nombre + ", Servicio=" + servicio + "]";
    }
}
