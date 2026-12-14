//Ejercicio 73 Gastos de Trasporte
import java.util.Scanner;

public class GastosTrasporte {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        double[] gastos = new double[7];
        double total = 0, mayor = 0, menor = 0;
        int diaMayor = 0, diaMenor = 0;
        int sobre = 0;

        // Ingresar y validar los gastos.
        for (int i = 0; i < 7; i++) {
            System.out.print("Ingrese gasto: ");
            gastos[i] = sc.nextDouble();

            while (gastos[i] < 0) {
                System.out.print("Ingrese un gasto válido: ");
                gastos[i] = sc.nextDouble();
            }

            // Acumular los gastos.
            total += gastos[i];

            // Identificar el mayor y menor gasto.
            if (i == 0 || gastos[i] > mayor) {
                mayor = gastos[i];
                diaMayor = i + 1;
            }

            if (i == 0 || gastos[i] < menor) {
                menor = gastos[i];
                diaMenor = i + 1;
            }
        }

        // Calcular el promedio semanal.
        double promedio = total / 7;

        // Contar los días que superaron el promedio.
        for (double g : gastos) {
            if (g > promedio)
                sobre++;
        }

        // Mostrar los resultados.
        System.out.println("Total: " + total);
        System.out.println("Promedio: " + promedio);
        System.out.println("Mayor: " + mayor + " Día: " + diaMayor);
        System.out.println("Menor: " + menor + " Día: " + diaMenor);
        System.out.println("Sobre promedio: " + sobre);

        // Recomendar ahorro si el total supera 20 dólares.
        if (total > 20)
            System.out.println("Se recomienda ahorrar");
    }
}
