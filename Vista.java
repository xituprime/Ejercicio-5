/*
 * Clase: Vista
 * Autor: Axel Antonio Xitumul Chen
 * Carnet: 25783
 * Descripción: Interfaz gráfica con Swing que permite agregar y ejecutar procesos.
 *               El ID de cada proceso se genera automáticamente.
 */

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Vista extends JFrame {
    private final Controlador controlador; 
    private final DefaultListModel<Proceso> listModel;
    private final JList<Proceso> jListProcesos;
    private final JTextArea areaSalida;

    public Vista(Controlador controlador) {
        super("Simulador de Procesos - Axel 25783");
        this.controlador = controlador;

        // Modelo de lista visual
        listModel = new DefaultListModel<>();
        jListProcesos = new JList<>(listModel);
        areaSalida = new JTextArea(10, 40);
        areaSalida.setEditable(false);

        // Botones principales
        JButton btnAgregar = new JButton("Agregar Proceso");
        JButton btnEjecutar = new JButton("Ejecutar Todos");

        // Paneles
        JPanel panelBotones = new JPanel();
        panelBotones.add(btnAgregar);
        panelBotones.add(btnEjecutar);

        JPanel panelLista = new JPanel(new BorderLayout());
        panelLista.setBorder(BorderFactory.createTitledBorder("Procesos"));
        panelLista.add(new JScrollPane(jListProcesos), BorderLayout.CENTER);

        JPanel panelSalida = new JPanel(new BorderLayout());
        panelSalida.setBorder(BorderFactory.createTitledBorder("Salida"));
        panelSalida.add(new JScrollPane(areaSalida), BorderLayout.CENTER);

        // Organización general
        setLayout(new BorderLayout());
        add(panelLista, BorderLayout.WEST);
        add(panelSalida, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        // Acciones de botones
        btnAgregar.addActionListener(e -> mostrarDialogoAgregar());
        btnEjecutar.addActionListener(e -> ejecutarProcesos());

        // Ajustes básicos de ventana
        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // Muestra un cuadro para agregar un proceso nuevo
    private void mostrarDialogoAgregar() {
        // Lista de tipos disponibles
        String[] tipos = {"CPU", "IO", "Daemon", "Red", "Memoria", "Impresion", "Seguridad"};
        String tipo = (String) JOptionPane.showInputDialog(
                this, "Tipo de proceso:", "Agregar nuevo proceso",
                JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]
        );
        if (tipo == null) return;

        try {
            // Solo pedimos el nombre, el PID se genera solo
            String nombre = JOptionPane.showInputDialog("Nombre del proceso:");

            Proceso nuevo = null;

            // Según el tipo, se piden los datos que necesita cada uno
            switch (tipo) {
                case "CPU":
                    double uso = Double.parseDouble(JOptionPane.showInputDialog("Uso CPU (%):"));
                    nuevo = new ProcesoCPU(nombre, uso);
                    break;

                case "IO":
                    String disp = JOptionPane.showInputDialog("Nombre del dispositivo:");
                    nuevo = new ProcesoIO(nombre, disp);
                    break;

                case "Daemon":
                    String serv = JOptionPane.showInputDialog("Nombre del servicio:");
                    nuevo = new Daemon(nombre, serv);
                    break;

                case "Red":
                    int ancho = Integer.parseInt(JOptionPane.showInputDialog("Ancho de banda (Mbps):"));
                    nuevo = new ProcesoRed(nombre, ancho);
                    break;

                case "Memoria":
                    int mem = Integer.parseInt(JOptionPane.showInputDialog("Memoria requerida (MB):"));
                    nuevo = new ProcesoMemoria(nombre, mem);
                    break;

                case "Impresion":
                    String imp = JOptionPane.showInputDialog("Nombre de la impresora:");
                    nuevo = new ProcesoImpresion(nombre, imp);
                    break;

                case "Seguridad":
                    String nivel = JOptionPane.showInputDialog("Nivel de seguridad (ALTO/MEDIO/BAJO):");
                    nuevo = new ProcesoSeguridad(nombre, nivel);
                    break;
            }

            // Se agrega al controlador y a la lista visual
            if (nuevo != null) {
                controlador.agregarProceso(nuevo);
                listModel.addElement(nuevo);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingresa solo números donde se piden valores numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al crear el proceso.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Ejecuta todos los procesos existentes
    private void ejecutarProcesos() {
        List<String> resultados = controlador.ejecutarProcesos();
        areaSalida.append("=== Resultados de Ejecución ===\n");
        for (String r : resultados) {
            areaSalida.append(r + "\n");
        }
        areaSalida.append("\n");
    }
}
