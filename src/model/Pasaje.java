package model;

import java.time.LocalDate;

public abstract class Pasaje {

    private String aerolinea;
    private String numeroVuelo;
    private String ciudadSalida;
    private String ciudadLlegada;
    private LocalDate fechaSalida;
    private double kilometros;

    public Pasaje(String aerolinea, String numeroVuelo, String ciudadSalida, String ciudadLlegada, LocalDate fechaSalida, double kilometros) {
        this.aerolinea = aerolinea;
        this.numeroVuelo = numeroVuelo;
        this.ciudadSalida = ciudadSalida;
        this.ciudadLlegada = ciudadLlegada;
        this.fechaSalida = fechaSalida;
        this.kilometros = kilometros;
    }

    // Método abstracto: cada tipo de pasaje calcula su precio diferente
    public abstract double calcularValor();

    // Getters y Setters
    public String getAerolinea() { return aerolinea; }
    public void setAerolinea(String aerolinea) { this.aerolinea = aerolinea; }

    public String getNumeroVuelo() { return numeroVuelo; }
    public void setNumeroVuelo(String numeroVuelo) { this.numeroVuelo = numeroVuelo; }

    public String getCiudadSalida() { return ciudadSalida; }
    public void setCiudadSalida(String ciudadSalida) { this.ciudadSalida = ciudadSalida; }

    public String getCiudadLlegada() { return ciudadLlegada; }
    public void setCiudadLlegada(String ciudadLlegada) { this.ciudadLlegada = ciudadLlegada; }

    public LocalDate getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(LocalDate fechaSalida) { this.fechaSalida = fechaSalida; }

    public double getKilometros() { return kilometros; }
    public void setKilometros(double kilometros) { this.kilometros = kilometros; }

    @Override
    public String toString() {
        return "Aerolínea: " + aerolinea +
               "\nVuelo: " + numeroVuelo +
               "\nRuta: " + ciudadSalida + " → " + ciudadLlegada +
               "\nFecha: " + fechaSalida +
               "\nKilómetros: " + kilometros;
    }
}