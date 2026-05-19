
package model;

import java.time.LocalDate;

public class Event {

    private LocalDate fecha;
    private double duracion;


    public Event(LocalDate fecha, double duracion) {
        this.fecha = fecha;
        this.duracion = duracion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) { 
        this.fecha = fecha;
    }

    public double getDuracion() {
        return duracion;
    }

    public void setDuracion(double duracion) { 
        this.duracion = duracion;
    }

}
