/*
 * Nombre: Joan Enriquez
 * Materia: Fundamentos de Programación
 * Ejercicio: Venta de entradas al cine
 */

import java.util.Scanner;

public class VentaEntradas {

    // Imprime el encabezado entre dos líneas de =
    static void mostrarTitulo() {
        System.out.println("====================");
        System.out.println("CINE ESPE - TICKET");
        System.out.println("====================");
    }

    // Devuelve la cantidad de entradas por el precio
    static double calcularSubtotal(int entradas, double precio) {
        return entradas * precio;
    }

    // Devuelve true si se compran 5 entradas o más
    static boolean tieneDescuento(int entradas) {
        return entradas >= 5;
    }

    // Devuelve el 10 % del subtotal si hay descuento, y 0 si no lo hay
    static double calcularDescuento(double subtotal, int entradas) {
        if (tieneDescuento(entradas)) {
            return subtotal * 0.10;
        }
        return 0;
    }

    // 1 punto por cada $5 completos del total (usa cast a int)
    static int calcularPuntos(double total) {
        return (int) (total / 5);
    }

    // Imprime todos los valores con 2 decimales, salvo los puntos
    static void mostrarTicket(String nombre, double subtotal, double descuento, double total, int puntos) {
        System.out.println("Cliente: " + nombre);
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("Descuento: $%.2f%n", descuento);
        System.out.printf("Total a pagar: $%.2f%n", total);
        System.out.println("Puntos ganados: " + puntos);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del cliente: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad de entradas: ");
        int entradas = sc.nextInt();

        System.out.print("Precio de cada entrada: ");
        double precio = sc.nextDouble();

        double subtotal = calcularSubtotal(entradas, precio);
        double descuento = calcularDescuento(subtotal, entradas);
        double total = subtotal - descuento;
        int puntos = calcularPuntos(total);

        mostrarTitulo();
        mostrarTicket(nombre, subtotal, descuento, total, puntos);

        sc.close();
    }
}
