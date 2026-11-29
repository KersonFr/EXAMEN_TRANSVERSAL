package com.example.examen_transversal.Modelos;

public class Aeronave {
    private String matricula;
    private String fabricante;
    private String modelo;
    private int anoFabricacion;
    private double horasVuelo;
    private String estado;

    public Aeronave(String matricula, String fabricante, String modelo, int anoFabricacion, double horasVuelo, String estado) {
        this.matricula = matricula;
        this.fabricante = fabricante;
        this.modelo = modelo;
        this.anoFabricacion = anoFabricacion;
        this.horasVuelo = horasVuelo;
        this.estado = estado;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnoFabricacion() {
        return anoFabricacion;
    }

    public void setAnoFabricacion(int anoFabricacion) {
        this.anoFabricacion = anoFabricacion;
    }

    public double getHorasVuelo() {
        return horasVuelo;
    }

    public void setHorasVuelo(double horasVuelo) {
        this.horasVuelo = horasVuelo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
