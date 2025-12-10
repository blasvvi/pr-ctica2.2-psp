package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class ControlArchivo {

    // Método 1: Crea el fichero binario a partir del texto [cite: 78, 273]
    public void crear(String fichorigen, String fichdestino) {
        File ftexto = new File(fichorigen);
        if (ftexto.exists()) {
            try (BufferedReader bf = new BufferedReader(new FileReader(ftexto));
                 ObjectOutputStream os = new ObjectOutputStream(new FileOutputStream(fichdestino))) {

                String linea;
                while ((linea = bf.readLine()) != null) {
                    // Descomponer la línea por comas [cite: 291]
                    StringTokenizer st = new StringTokenizer(linea, ",");

                    int horas = Integer.parseInt(st.nextToken().trim());
                    int minutos = Integer.parseInt(st.nextToken().trim());
                    String nombre = st.nextToken().trim();

                    float[] audiencia_seg = new float[4];
                    for (int i = 0; i < 4; i++) {
                        audiencia_seg[i] = Float.parseFloat(st.nextToken().trim());
                    }

                    medicion obj = new medicion(horas, minutos, nombre, audiencia_seg);
                    os.writeObject(obj); // Escribir objeto [cite: 300]
                }
                JOptionPane.showMessageDialog(null, "Proceso de creación terminado.");

            } catch (IOException | NumberFormatException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error procesando el archivo.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "El archivo de texto no existe.");
        }
    }

    // Método auxiliar: Lee el fichero de objetos y devuelve una lista
    public ArrayList<medicion> paraMostrar(String nomfich) {
        ArrayList<medicion> lista = new ArrayList<>();
        File f = new File(nomfich);
        if(!f.exists()) return lista;

        try (ObjectInputStream is = new ObjectInputStream(new FileInputStream(f))) {
            while (true) {
                try {
                    Object aux = is.readObject();
                    if (aux instanceof medicion) {
                        lista.add((medicion) aux);
                    }
                } catch (EOFException e) {
                    break; // Fin del fichero
                }
            }
        } catch (IOException | ClassNotFoundException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    // Método 2: Llena la tabla con los datos del fichero de objetos [cite: 209, 360]
    public void LlenarTabla(String nombrefich, DefaultTableModel m, JTable tabla) {
        ArrayList<medicion> lista = paraMostrar(nombrefich);

        // Limpiar tabla anterior si es necesario
        m.setRowCount(0);

        for (medicion md : lista) {
            Object[] fila = new Object[8];
            fila[0] = md.getHoras();
            fila[1] = md.getMinutos();
            fila[2] = md.getNombre();

            float[] aud = md.getAudiencia_seg();
            float total = 0;

            // Segmentos individuales
            fila[3] = aud[0];
            fila[4] = aud[1];
            fila[5] = aud[2];
            fila[6] = aud[3];

            // Calcular total de la fila [cite: 378]
            for (float v : aud) total += v;
            fila[7] = total;

            m.addRow(fila);
        }
    }

    // Método 3: Carga la matriz de estadísticas [cite: 227, 386]
    public int[][] CargarMatriz(String nomfich) {
        int[][] matriz = new int[3][4]; // [Canales][Franjas]
        ArrayList<medicion> lista = paraMostrar(nomfich);

        for (medicion obj : lista) {
            int fila = 0;
            int columna = 0;

            // Determinar fila por nombre de cadena [cite: 414-419]
            if (obj.getNombre().equalsIgnoreCase("cad1")) fila = 0;
            else if (obj.getNombre().equalsIgnoreCase("cad2")) fila = 1;
            else if (obj.getNombre().equalsIgnoreCase("cad3")) fila = 2;

            // Determinar columna por franja horaria [cite: 421]
            int hora = obj.getHoras();
            if (hora >= 0 && hora < 7) columna = 0;      // Madrugada
            else if (hora >= 7 && hora < 14) columna = 1; // Mañana
            else if (hora >= 14 && hora < 20) columna = 2; // Tarde
            else columna = 3;                             // Prime Time (>= 20)

            // Calcular total personas (valor * 10000) [cite: 51, 411]
            float[] seg = obj.getAudiencia_seg();
            int totalPersonas = 0;
            for (float v : seg) {
                totalPersonas += (v * 10000);
            }

            matriz[fila][columna] += totalPersonas;
        }
        return matriz;
    }

    // Método 4: Muestra la matriz estadística en JTable [cite: 230, 458]
    public void MostrarMatriz(String nombrefich, DefaultTableModel m, JTable tabla) {
        String[] nombre_cad = {"cad1", "cad2", "cad3"};
        int[][] matriz = CargarMatriz(nombrefich);

        m.setRowCount(0);

        for (int i = 0; i < matriz.length; i++) {
            Object[] fila = new Object[6];
            fila[0] = nombre_cad[i]; // Nombre cadena

            int total_cadena = 0;
            for (int j = 0; j < matriz[0].length; j++) {
                fila[j + 1] = matriz[i][j]; // Valores franjas
                total_cadena += matriz[i][j];
            }
            fila[5] = total_cadena; // Total fila [cite: 471]
            m.addRow(fila);
        }
    }
}