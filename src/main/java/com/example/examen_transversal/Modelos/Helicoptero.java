package com.example.examen_transversal.Modelos;

public class Helicoptero extends Aeronave {
    private int cantidadAspas;
    private String trenAterrizaje;

    public Helicoptero(String matricula, String fabricante, String modelo, int anoFabricacion, double horasVuelo, String estado, int cantidadAspas, String trenAterrizaje) {
        super(matricula, fabricante, modelo, anoFabricacion, horasVuelo, estado);
        this.cantidadAspas = cantidadAspas;
        this.trenAterrizaje = trenAterrizaje;
    }

    public int getCantidadAspas() {
        return cantidadAspas;
    }

    public void setCantidadAspas(int cantidadAspas) {
        this.cantidadAspas = cantidadAspas;
    }

    public String getTrenAterrizaje() {
        return trenAterrizaje;
    }

    public void setTrenAterrizaje(String trenAterrizaje) {
        this.trenAterrizaje = trenAterrizaje;
    }
}