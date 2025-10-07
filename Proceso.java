/*
 * Clase: Proceso
 * Autor: Axel Antonio Xitumul Chen
 * Carnet: 25783
 * Descripción: Clase abstracta base para todos los procesos.
 */

public abstract class Proceso {
    // Atributos protegidos
    protected int pid;
    protected String nombre;

    // Contador estático para generar IDs automáticos
    private static int contadorPid = 1;

    // Constructor con PID automático
    public Proceso(String nombre) {
        this.pid = contadorPid++;
        this.nombre = nombre;
    }

    // Getters y setters
    public int getPid() { return pid; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    // Método abstracto polimórfico
    protected abstract String ejecutar();

    @Override
    public String toString() {
        return "Proceso [PID=" + pid + ", Nombre=" + nombre + "]";
    }
}
