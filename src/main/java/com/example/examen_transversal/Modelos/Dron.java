package com.example.examen_transversal.Modelos;

public class Dron extends Aeronave{
    private int tiempoVuelo;
    private String categoria;

    public Dron(String matricula, String fabricante, String modelo, int anoFabricacion, double horasVuelo, String estado, int tiempoVuelo, String categoria) {
        super(matricula, fabricante, modelo, anoFabricacion, horasVuelo, estado);
        this.tiempoVuelo = tiempoVuelo;
        this.categoria = categoria;
    }

    public int getTiempoVuelo() {
        return tiempoVuelo;
    }

    public void setTiempoVuelo(int tiempoVuelo) {
        this.tiempoVuelo = tiempoVuelo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
