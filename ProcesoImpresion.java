/*
 * Clase: ProcesoImpresion
 * Autor: Axel Antonio Xitumul Chen
 * Carnet: 25783
 * Descripción: Proceso que representa una tarea de impresión.
 */

public class ProcesoImpresion extends Proceso {
    private String impresora;

    public ProcesoImpresion(String nombre, String impresora) {
        super(nombre);
        this.impresora = impresora;
    }

    public String getImpresora() { return impresora; }
    public void setImpresora(String impresora) { this.impresora = impresora; }

    @Override
    protected String ejecutar() {
        return "Impresión [PID=" + pid + ", Nombre=" + nombre + "] -> Enviando a impresora: " + impresora + ".";
    }

    @Override
    public String toString() {
        return "Impresión [PID=" + pid + ", Nombre=" + nombre + ", Impresora=" + impresora + "]";
    }
}
