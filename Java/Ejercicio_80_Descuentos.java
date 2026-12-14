// Ejercicio 80 Descuentos
import java.util.Scanner;

public class  Descuentos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar los arreglos y las variables.
        double[] precios = new double[7];
        double[] finales = new double[7];
        double totalOriginal = 0, totalFinal = 0;
        int descuentos = 0;

        // Ingresar los precios originales.
        for (int i = 0; i < 7; i++) {
            System.out.print("Ingrese precio: ");
            precios[i] = sc.nextDouble();

            // Acumular el total original.
            totalOriginal += precios[i];

            // Aplicar descuento si supera 15 dólares.
            if (precios[i] > 15) {
                finales[i] = precios[i] * 0.90;
                descuentos++;
            } else {
                finales[i] = precios[i];
            }

            // Acumular el total final.
            totalFinal += finales[i];
        }

        // Calcular el ahorro total.
        double ahorro = totalOriginal - totalFinal;

        // Mostrar los precios originales y finales.
        for (int i = 0; i < 7; i++) {
            System.out.println(precios[i] + " -> " + finales[i]);
        }

        // Mostrar los resultados generales.
        System.out.println("Total original: " + totalOriginal);
        System.out.println("Total final: " + totalFinal);
        System.out.println("Descuentos: " + descuentos);
        System.out.println("Ahorro: " + ahorro);
    }
}
