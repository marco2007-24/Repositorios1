// Ejercicio 77 Ventas
import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        double[] ventas = new double[6];
        double total = 0, mayor = 0, menor = 0;
        int diaMayor = 0, diaMenor = 0;
        int sobre100 = 0;

        // Ingresar las ventas de los seis días.
        for (int i = 0; i < 6; i++) {
            System.out.print("Ingrese venta: ");
            ventas[i] = sc.nextDouble();

            // Acumular el total de ventas.
            total += ventas[i];

            // Identificar la venta mayor y menor.
            if (i == 0 || ventas[i] > mayor) {
                mayor = ventas[i];
                diaMayor = i + 1;
            }
            if (i == 0 || ventas[i] < menor) {
                menor = ventas[i];
                diaMenor = i + 1;
            }

            // Contar los días que superaron los 100 dólares.
            if (ventas[i] > 100)
                sobre100++;
        }

        // Calcular el promedio y porcentaje.
        double promedio = total / 6;
        double porcentaje = sobre100 * 100.0 / 6;

        // Mostrar los resultados.
        System.out.println("Total: " + total);
        System.out.println("Promedio: " + promedio);
        System.out.println("Mayor: " + mayor + " Día: " + diaMayor);
        System.out.println("Menor: " + menor + " Día: " + diaMenor);
        System.out.println("Días sobre $100: " + sobre100);
        System.out.println("Porcentaje: " + porcentaje + "%");
    }
}
