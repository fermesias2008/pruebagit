package model;

import java.time.LocalDate;

public class PasajeEconomico extends Pasaje {

    private int grupoAbordaje;

    public PasajeEconomico(String aerolinea, String numeroVuelo, String ciudadSalida, String ciudadLlegada, LocalDate fechaSalida, double kilometros, int grupoAbordaje) {
        super(aerolinea, numeroVuelo, ciudadSalida, ciudadLlegada, fechaSalida, kilometros);
        this.grupoAbordaje = grupoAbordaje;
    }

    @Override
    public double calcularValor() {
        return 50000 + (getKilometros() * 80); // valor base + valor por km
    }

    public int getGrupoAbordaje() { return grupoAbordaje; }
    public void setGrupoAbordaje(int grupoAbordaje) { this.grupoAbordaje = grupoAbordaje; }

    @Override
    public String toString() {
        return super.toString() +
               "\nClase: Económica" +
               "\nGrupo de abordaje: " + grupoAbordaje +
               "\nValor: $" + calcularValor();
    }
}