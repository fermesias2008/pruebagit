package ui;

import controller.Controller;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Controller controller = new Controller();

        // ─── REGISTRAR USUARIOS ──────────────────────────────

        // Usuarios regulares
        controller.agregarUsuario("Juan Pérez", 1001, "juan@mail.com", 3001234567L, 500000);
        controller.agregarUsuario("María Gómez", 1002, "maria@mail.com", 3009876543L, 800000);

        // Usuarios premium (con distintos totales comprados para probar descuentos)
        controller.agregarUsuarioPremium("Ana López", 2001, "ana@mail.com", 3111111111L, 1500000, LocalDate.of(2024, 1, 15));
        // Ana tiene 1 millón completo → descuento adicional 1% → total 11%

        controller.agregarUsuarioPremium("Carlos Ruiz", 2002, "carlos@mail.com", 3222222222L, 5300000, LocalDate.of(2023, 6, 10));
        // Carlos tiene 5 millones completos → descuento adicional 5% → total 15%

        controller.agregarUsuarioPremium("Laura Torres", 2003, "laura@mail.com", 3333333333L, 800000, LocalDate.of(2024, 3, 20));
        // Laura tiene 0 millones completos → descuento adicional 0% → total 10%

        // ─── REGISTRAR PASAJES ───────────────────────────────

        controller.agregarPasajeEconomico("Avianca", "AV101", "Cali", "Bogotá", LocalDate.of(2025, 8, 10), 300, 6);
        controller.agregarPasajeEjecutivo("Latam", "LA205", "Medellín", "Cartagena", LocalDate.of(2025, 9, 5), 500, "3A");

        // ─── RF3: DESPLEGAR TODOS LOS USUARIOS (polimorfismo) ─

        System.out.println("════════════════════════════════");
        System.out.println("       LISTA DE USUARIOS        ");
        System.out.println("════════════════════════════════");
        System.out.println(controller.desplegarUsuarios());

        // ─── RF4: CONTAR PREMIUM CON DESCUENTO > 10% ─────────

        System.out.println("════════════════════════════════");
        System.out.println("Usuarios premium con descuento mayor al 10%: " 
                           + controller.contarPremiumConDescuentoSuperior());
        System.out.println("════════════════════════════════\n");

        // ─── RF5: CALCULAR VALOR DE PASAJE ───────────────────

        // Usuario regular compra pasaje económico (índice 0 y 0)
        System.out.println(controller.calcularValorPasaje(0, 0));
        System.out.println();

        // Usuario premium compra pasaje ejecutivo (índice 1 y 3 = Carlos)
        System.out.println(controller.calcularValorPasaje(1, 3));
    }
}