package com.example.examen_transversal.Modelos;

public class Dron extends Aeronave{
    private int tiempoVuelo;
    private String categoria;
    private static final int costo_base = 15000;
    private static final int costo_hora_vuelo = 2000;
    private static final int costo_autonomia = 500;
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

    @Override
    public String getTipo() {
        return "Dron";
    }

    @Override
    public int getCosto() {
        return (int) (costo_base + (getHorasVuelo() * costo_hora_vuelo) + (tiempoVuelo * costo_autonomia));
    }
}
