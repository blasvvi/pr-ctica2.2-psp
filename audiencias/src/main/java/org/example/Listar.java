package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;

public class Listar extends JFrame {
    private JTable tabla;
    private DefaultTableModel m;
    private ControlArchivo miarchivo = new ControlArchivo(); // Instancia del controlador

    public Listar() {
        initComponents();
        PrepararTabla(); // Configura las columnas al iniciar
    }

    private void initComponents() {
        setTitle("MOSTRAR Mediciones de Audiencias"); // [cite: 83]
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Panel Superior (Botón) ---
        JPanel panelSuperior = new JPanel();
        JButton btnElegir = new JButton("Elegir Nombre y Camino"); // [cite: 84]
        panelSuperior.add(new JLabel("Nombre Archivo Objetos: "));
        panelSuperior.add(btnElegir);
        add(panelSuperior, BorderLayout.NORTH);

        // --- Panel Central (Tabla) ---
        // La tabla se inicializa vacía, se configura en PrepararTabla
        tabla = new JTable();
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // --- Panel Inferior (Salir) ---
        JPanel panelInferior = new JPanel();
        JButton btnSalir = new JButton("Salir"); // [cite: 204]
        panelInferior.add(btnSalir);
        add(panelInferior, BorderLayout.SOUTH);

        // --- Eventos ---

        // Acción del botón Elegir [cite: 527-540]
        btnElegir.addActionListener(evt -> {
            JFileChooser elegirFichero = new JFileChooser();
            elegirFichero.setCurrentDirectory(new File(".")); // Empieza en la carpeta del proyecto
            int resp = elegirFichero.showOpenDialog(this);

            if (resp == JFileChooser.APPROVE_OPTION) {
                String nombrefich = elegirFichero.getSelectedFile().toString(); // Obtiene la ruta
                // Llama al método de ControlArchivo para llenar la tabla [cite: 536]
                miarchivo.LlenarTabla(nombrefich, m, tabla);
            }
        });

        // Acción del botón Salir [cite: 549-551]
        btnSalir.addActionListener(evt -> this.dispose());
    }

    // Método para configurar las columnas de la tabla [cite: 541-548]
    private void PrepararTabla() {
        String[] titulos = {"Horas", "Minutos", "Nombre", "Niños", "Jóvenes", "Adultos", "Mayores", "Todos"};
        m = new DefaultTableModel(null, titulos);
        tabla.setModel(m);
    }

    public static void main(String[] args) {
        // Ejecuta la ventana
        SwingUtilities.invokeLater(() -> new Listar().setVisible(true));
    }
}