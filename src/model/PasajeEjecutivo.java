package model;

import java.time.LocalDate;

public class PasajeEjecutivo extends Pasaje {

    private String codigoSilla;

    public PasajeEjecutivo(String aerolinea, String numeroVuelo, String ciudadSalida, String ciudadLlegada, LocalDate fechaSalida, double kilometros, String codigoSilla) {
        super(aerolinea, numeroVuelo, ciudadSalida, ciudadLlegada, fechaSalida, kilometros);
        this.codigoSilla = codigoSilla;
    }

    @Override
    public double calcularValor() {
        return 80000 + (getKilometros() * 120); // valor base + valor por km
    }

    public String getCodigoSilla() { return codigoSilla; }
    public void setCodigoSilla(String codigoSilla) { this.codigoSilla = codigoSilla; }

    @Override
    public String toString() {
        return super.toString() +
               "\nClase: Ejecutiva" +
               "\nCódigo de silla: " + codigoSilla +
               "\nValor: $" + calcularValor();
    }
}