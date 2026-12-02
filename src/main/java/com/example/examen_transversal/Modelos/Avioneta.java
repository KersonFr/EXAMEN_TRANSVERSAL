package com.example.examen_transversal.Modelos;

public class Avioneta extends Aeronave{
    private int plazas;
    private String tipoMotor;
    private static final int costo_base = 50000;
    private static final int costo_hora_vuelo = 10000;
    private static final int valor_plaza = 5000;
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

    @Override
    public String getTipo() {
        return "Avioneta";
    }

    @Override
    public int getCosto() {
        return (int) (costo_base + (getHorasVuelo() * costo_hora_vuelo) + (plazas * valor_plaza));
    }
}
