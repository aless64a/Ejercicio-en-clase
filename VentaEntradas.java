/*
 * Nombre: Joan Enriquez
 * Materia: Fundamentos de Programación
 * Ejercicio: Venta de entradas al cine
 */

import java.util.Scanner;

public class VentaEntradas {

    
    static void mostrarTitulo() {
        System.out.println("====================");
        System.out.println("CINE ESPE - TICKET");
        System.out.println("====================");
    }

    
    static double calcularSubtotal(int entradas, double precio) {
        return entradas * precio;
    }

    
    static boolean tieneDescuento(int entradas) {
        return entradas >= 5;
    }

    total si hay descuento, y 0 si no lo hay
    static double calcularDescuento(double subtotal, int entradas) {
        if (tieneDescuento(entradas)) {
            return subtotal * 0.10;
        }
        return 0;
    }

    
    static int calcularPuntos(double total) {
        return (int) (total / 5);
    }

    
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
