package com.example.examen_transversal.Modelos;

public class Avioneta extends Aeronave{
    private int plazas;
    private String tipoMotor;

    public Avioneta(String matricula, String fabricante, String modelo, int anoFabricacion, double horasVuelo, String estado, int plazas, String tipoMotor) {
        super(matricula, fabricante, modelo, anoFabricacion, horasVuelo, estado);
        this.plazas = plazas;
        this.tipoMotor = tipoMotor;
    }

    public int getPlazas() {
        return plazas;
    }

    public void setPlazas(int plazas) {
        this.plazas = plazas;
    }

    public String getTipoMotor() {
        return tipoMotor;
    }

    public void setTipoMotor(String tipoMotor) {
        this.tipoMotor = tipoMotor;
    }
}
