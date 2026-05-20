package controller;

import model.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class Controller {

    private ArrayList<User> usuarios;
    private ArrayList<Pasaje> pasajes;
    private static final int MAX_USUARIOS = 15;
    private static final int MAX_PASAJES = 10;

    public Controller() {
        usuarios = new ArrayList<>();
        pasajes = new ArrayList<>();
    }

    // ─── USUARIOS ───────────────────────────────────────────

    // RF1: Agregar usuario regular
    public boolean agregarUsuario(String nombreCompleto, int documento, String email, long telefono, double totalComprado) {
        if (usuarios.size() < MAX_USUARIOS) {
            User nuevo = new User(nombreCompleto, documento, email, telefono, totalComprado);
            usuarios.add(nuevo);
            return true;
        }
        return false; // ya hay 15 usuarios
    }

    // RF1: Agregar usuario premium
    public boolean agregarUsuarioPremium(String nombreCompleto, int documento, String email, long telefono, double totalComprado, LocalDate fechaInscripcion) {
        if (usuarios.size() < MAX_USUARIOS) {
            UserPremium nuevo = new UserPremium(nombreCompleto, documento, email, telefono, totalComprado, fechaInscripcion);
            usuarios.add(nuevo);
            return true;
        }
        return false;
    }

    // RF3: Desplegar todos los usuarios (POLIMORFISMO - NO usa instanceof)
    public String desplegarUsuarios() {
        String resultado = "";
        for (int i = 0; i < usuarios.size(); i++) {
            resultado += "─────────────────\n";
            resultado += usuarios.get(i).toString() + "\n"; // polimorfismo: llama al toString correcto
        }
        return resultado;
    }

    // RF4: Contar premium con descuento mayor al 10% (USA instanceof, NO polimorfismo)
    public int contarPremiumConDescuentoSuperior() {
        int contador = 0;
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i) instanceof UserPremium) {
                UserPremium up = (UserPremium) usuarios.get(i);
                if (up.calcularDescuentoTotal() > 10) {
                    contador++;
                }
            }
        }
        return contador;
    }

    // ─── PASAJES ────────────────────────────────────────────

    // RF2: Agregar pasaje económico
    public boolean agregarPasajeEconomico(String aerolinea, String numeroVuelo, String ciudadSalida, String ciudadLlegada, LocalDate fechaSalida, double kilometros, int grupoAbordaje) {
        if (pasajes.size() < MAX_PASAJES) {
            PasajeEconomico nuevo = new PasajeEconomico(aerolinea, numeroVuelo, ciudadSalida, ciudadLlegada, fechaSalida, kilometros, grupoAbordaje);
            pasajes.add(nuevo);
            return true;
        }
        return false;
    }

    // RF2: Agregar pasaje ejecutivo
    public boolean agregarPasajeEjecutivo(String aerolinea, String numeroVuelo, String ciudadSalida, String ciudadLlegada, LocalDate fechaSalida, double kilometros, String codigoSilla) {
        if (pasajes.size() < MAX_PASAJES) {
            PasajeEjecutivo nuevo = new PasajeEjecutivo(aerolinea, numeroVuelo, ciudadSalida, ciudadLlegada, fechaSalida, kilometros, codigoSilla);
            pasajes.add(nuevo);
            return true;
        }
        return false;
    }

    // RF5: Calcular valor de un pasaje para un usuario (con descuento si es premium)
    public String calcularValorPasaje(int indicePasaje, int indiceUsuario) {
        Pasaje pasaje = pasajes.get(indicePasaje);
        User usuario = usuarios.get(indiceUsuario);
        double valorBase = pasaje.calcularValor();
        double valorFinal = valorBase;
        double descuento = 0;

        if (usuario instanceof UserPremium) {
            UserPremium up = (UserPremium) usuario;
            descuento = up.calcularDescuentoTotal();
            valorFinal = valorBase - (valorBase * descuento / 100);
        }

        return "─── RESUMEN DE RESERVA ───\n" +
               pasaje.toString() + "\n" +
               "Valor base: $" + valorBase + "\n" +
               "Descuento aplicado: " + descuento + "%\n" +
               "Valor final: $" + valorFinal + "\n" +
               "Usuario: " + usuario.getNombreCompleto();
    }

    // Getters de las listas
    public ArrayList<User> getUsuarios() { return usuarios; }
    public ArrayList<Pasaje> getPasajes() { return pasajes; }
}
