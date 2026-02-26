public class Ejercicio5 {

    public static void main(String[] args) {
/**
 * Descripción: Método principal que coordina el cálculo del subtotal,
 * el IVA y el total de una compra, mostrando los resultados en pantalla.
 *
 * @param args Arreglo de cadenas que recibe argumentos desde la línea de comandos.
 */

        System.out.println("Bienvenido, vamos a generar su factura");

        double precio = 4000;
        double cantidad = 2;

        double sub = subtotal(precio, cantidad);
        double ivaCalculado = calcularIVA(sub);
        double total = sub + ivaCalculado;

        System.out.println("Subtotal: " + sub);
        System.out.println("IVA (16%): " + ivaCalculado);
        System.out.println("Total a pagar: " + total);
    }

    public static double subtotal(double precio, double cantidad) {
/**
 * Descripción: Calcula el subtotal de una compra multiplicando
 * el precio por la cantidad.
 *
 * @param precio Valor unitario del producto.
 * @param cantidad Número de productos comprados.
 * @return Valor tipo double que representa el subtotal de la compra.
 */
        return precio * cantidad;
    }

    public static double calcularIVA(double subtotal) {
/**
 * Descripción: Calcula el IVA (16%) a partir del subtotal.
 *
 * @param subtotal Valor base sobre el cual se calcula el impuesto.
 * @return Valor tipo double que representa el IVA calculado.
 */
        return subtotal * 0.16;
    }
}