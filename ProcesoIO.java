/*
 * Clase: ProcesoIO
 * Autor: Axel Antonio Xitumul Chen
 * Carnet: 25783
 * Descripción: Representa un proceso que trabaja con entrada/salida (E/S).
 */

public class ProcesoIO extends Proceso {
    private String dispositivo;

    public ProcesoIO(String nombre, String dispositivo) {
        super(nombre);
        this.dispositivo = dispositivo;
    }

    public String getDispositivo() { return dispositivo; }
    public void setDispositivo(String dispositivo) { this.dispositivo = dispositivo; }

    @Override
    protected String ejecutar() {
        return "IO [PID=" + pid + ", Nombre=" + nombre + "] -> Leyendo/escribiendo en: " + dispositivo + ".";
    }

    @Override
    public String toString() {
        return "IO [PID=" + pid + ", Nombre=" + nombre + ", Dispositivo=" + dispositivo + "]";
    }
}
