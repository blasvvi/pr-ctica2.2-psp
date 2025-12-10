package org.example;

import java.io.Serializable;

public class medicion implements Serializable {
    // Implementa Serializable para poder guardar los objetos en fichero binario [cite: 3]
    private int horas;
    private int minutos;
    private String nombre;
    private float[] audiencia_seg; // Se usa float por los decimales del txt [cite: 294]

    public medicion(int horas, int minutos, String nombre, float[] audiencia_seg) {
        this.horas = horas;
        this.minutos = minutos;
        this.nombre = nombre;
        this.audiencia_seg = audiencia_seg;
    }

    public int getHoras() { return horas; }
    public void setHoras(int horas) { this.horas = horas; }

    public int getMinutos() { return minutos; }
    public void setMinutos(int minutos) { this.minutos = minutos; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public float[] getAudiencia_seg() { return audiencia_seg; }
    public void setAudiencia_seg(float[] audiencia_seg) { this.audiencia_seg = audiencia_seg; }

    @Override
    public String toString() {
        return horas + ":" + minutos + " " + nombre;
    }
}