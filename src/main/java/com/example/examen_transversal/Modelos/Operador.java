package com.example.examen_transversal.Modelos;

public class Operador {
    private String nombre;
    private String rut;
    private int fono;

    public Operador(String nombre, String rut, int fono) {
        this.nombre = nombre;
        this.rut = rut;
        this.fono = fono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public int getFono() {
        return fono;
    }

    public void setFono(int fono) {
        this.fono = fono;
    }
}