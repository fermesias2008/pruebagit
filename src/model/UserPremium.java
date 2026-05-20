package model;

import java.time.LocalDate;

public class UserPremium extends User {

    private LocalDate fechaInscripcion;
    private double porcentajeDescuento;

    public UserPremium(String nombreCompleto, int documento, String email, long telefono, double totalComprado, LocalDate fechaInscripcion) {
        super(nombreCompleto, documento, email, telefono, totalComprado);
        this.fechaInscripcion = fechaInscripcion;
        this.porcentajeDescuento = 10; // base para todos los premium
    }

    // Descuento adicional: 1% por cada millón comprado
    public double calcularDescuentoAdicional() {
        return (int)(getTotalComprado() / 1000000) * 1; // 1% por cada millón con cast
    }

    // Descuento total = base (10%) + adicional
    public double calcularDescuentoTotal() {
        return porcentajeDescuento + calcularDescuentoAdicional();
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nFecha inscripción premium: " + fechaInscripcion +
               "\nDescuento base: " + porcentajeDescuento + "%" +
               "\nDescuento adicional: " + calcularDescuentoAdicional() + "%" +
               "\nDescuento total: " + calcularDescuentoTotal() + "%";
    }
}
