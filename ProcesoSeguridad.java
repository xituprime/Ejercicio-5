/*
 * Clase: ProcesoSeguridad
 * Autor: Axel Antonio Xitumul Chen
 * Carnet: 25783
 * Descripción: Proceso que representa monitoreo de seguridad.
 */

public class ProcesoSeguridad extends Proceso {
    private String nivel; // ALTO, MEDIO, BAJO

    public ProcesoSeguridad(String nombre, String nivel) {
        super(nombre);
        this.nivel = nivel;
    }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    @Override
    protected String ejecutar() {
        return "Seguridad [PID=" + pid + ", Nombre=" + nombre + "] -> Vigilando sistema con nivel: " + nivel + ".";
    }

    @Override
    public String toString() {
        return "Seguridad [PID=" + pid + ", Nombre=" + nombre + ", Nivel=" + nivel + "]";
    }
}
