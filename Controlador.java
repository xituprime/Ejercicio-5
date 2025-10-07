/*
 * Clase: Planificador
 * Autor: Axel Antonio Xitumul Chen
 * Carnet: 25783
 * Descripción: Controlador que guarda y ejecuta los procesos.
 */

import java.util.ArrayList;
import java.util.List;

public class Controlador {
    private final List<Proceso> procesos;

    public Controlador() {
        this.procesos = new ArrayList<>();
    }

    // Agrega un proceso nuevo al sistema
    public void agregarProceso(Proceso p) {
        if (p != null) procesos.add(p);
    }

    // Devuelve una copia de la lista de procesos
    public List<Proceso> getProcesos() {
        return new ArrayList<>(procesos);
    }

    // Ejecuta todos los procesos y devuelve los mensajes
    public List<String> ejecutarProcesos() {
        List<String> resultados = new ArrayList<>();
        for (Proceso p : procesos) {
            resultados.add(p.ejecutar());
        }
        return resultados;
    }
}
