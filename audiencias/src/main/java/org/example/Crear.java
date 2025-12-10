package org.example;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Crear extends JFrame {
    private JTextField txtOrigen, txtDestino;
    private JButton btnElegirOrigen, btnElegirDestino, btnCrear;
    private ControlArchivo control = new ControlArchivo();

    public Crear() {
        setTitle("Crear Archivo de Objetos");
        setSize(500, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1));

        // Panel Origen
        JPanel p1 = new JPanel();
        txtOrigen = new JTextField(20);
        btnElegirOrigen = new JButton("Elegir TXT");
        p1.add(new JLabel("Origen:"));
        p1.add(txtOrigen);
        p1.add(btnElegirOrigen);

        // Panel Destino
        JPanel p2 = new JPanel();
        txtDestino = new JTextField(20);
        btnElegirDestino = new JButton("Elegir OBJ");
        p2.add(new JLabel("Destino:"));
        p2.add(txtDestino);
        p2.add(btnElegirDestino);

        // Panel Botón
        JPanel p3 = new JPanel();
        btnCrear = new JButton("CREAR ARCHIVO");
        p3.add(btnCrear);

        add(p1); add(p2); add(p3);

        // Eventos
        btnElegirOrigen.addActionListener(e -> seleccionarFichero(txtOrigen));
        btnElegirDestino.addActionListener(e -> seleccionarFichero(txtDestino));

        btnCrear.addActionListener(e -> {
            if (!txtOrigen.getText().isEmpty() && !txtDestino.getText().isEmpty()) {
                control.crear(txtOrigen.getText(), txtDestino.getText()); // [cite: 78]
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona ambos archivos");
            }
        });
    }

    private void seleccionarFichero(JTextField txt) {
        JFileChooser fc = new JFileChooser();
        // Establecer directorio actual para facilitar pruebas
        fc.setCurrentDirectory(new File("."));
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txt.setText(fc.getSelectedFile().getAbsolutePath());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Crear().setVisible(true));
    }
}