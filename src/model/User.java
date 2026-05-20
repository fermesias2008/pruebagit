package model;

public class User {

    private String nombreCompleto;
    private int documento;
    private String email;
    private long telefono;
    private double totalComprado;

    public User(String nombreCompleto, int documento, String email, long telefono, double totalComprado) {
        this.nombreCompleto = nombreCompleto;
        this.documento = documento;
        this.email = email;
        this.telefono = telefono;
        this.totalComprado = totalComprado;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public int getDocumento() {
        return documento;
    }

    public void setDocumento(int documento) {
        this.documento = documento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getTelefono() {
        return telefono;
    }

    public void setTelefono(long telefono) {
        this.telefono = telefono;
    }

    public double getTotalComprado() {
        return totalComprado;
    }

    public void setTotalComprado(double totalComprado) {
        this.totalComprado = totalComprado;
    }
    @Override
    public String toString() {
        return "Nombre: " + nombreCompleto + 
               "\nDocumento: " + documento +
               "\nEmail: " + email + 
               "\nTeléfono: " + telefono +
               "\nTotal comprado: $" + totalComprado;
    }
}

