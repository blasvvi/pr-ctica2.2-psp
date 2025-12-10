package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;

public class CuotasPantalla extends JFrame {
    private JTable tabla;
    private DefaultTableModel modelo;
    private ControlArchivo control = new ControlArchivo();

    public CuotasPantalla() {
        setTitle("Cuotas de Pantalla (Estadísticas)");
        setSize(600, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JButton btnCargar = new JButton("Calcular Cuotas");
        add(btnCargar, BorderLayout.NORTH);

        // Tabla de estadísticas [cite: 217]
        String[] columnas = {"Cadena", "Madrugada", "Mañana", "Tarde", "Prime Time", "Total"};
        modelo = new DefaultTableModel(null, columnas);
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnCargar.addActionListener(e -> {
            JFileChooser fc = new JFileChooser();
            fc.setCurrentDirectory(new File("."));
            if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                String ruta = fc.getSelectedFile().getAbsolutePath();
                control.MostrarMatriz(ruta, modelo, tabla); // [cite: 230]
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CuotasPantalla().setVisible(true));
    }
}