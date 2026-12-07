// Ejercicio 65 Menú de Caja de Comercio Local (do-while)

import java.util.Scanner;

public class MenuCaja {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Variables
        double total = 0.0;
        int opcion;

        // Menú 
        do {
            System.out.println("1. Registrar venta  2. Aplicar descuento  3. Ver total  4. Salir");
            opcion = sc.nextInt();

            // Registrar venta
            if (opcion == 1) {
                System.out.print("Monto de la venta: ");
                double monto = sc.nextDouble();
                total += monto;

            // Aplicar descuento
            } else if (opcion == 2) {
                System.out.print("Porcentaje de descuento: ");
                double descuento = sc.nextDouble();
                total -= total * descuento / 100;

            // Ver total
            } else if (opcion == 3) {
                System.out.printf("Total actual: $%.2f\n", total);

            // Validar opción
            } else if (opcion != 4) {
                System.out.println("Opción inválida");
            }
        } while (opcion != 4);

        // Presentar resultado final
        System.out.printf("Total final del día: $%.2f\n", total);
        sc.close();
    }
}
