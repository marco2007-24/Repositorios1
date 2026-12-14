// Ejercicio 84  PromedioMovil
import java.util.Scanner;

public class PromedioMovil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        double[] temperaturas = new double[9];
        double suma = 0;
        int cantidadMayores = 0;
        double mayor = 0;

        // Ingresar las nueve temperaturas.
        for (int i = 0; i < 9; i++) {
            System.out.print("Ingrese temperatura: ");
            temperaturas[i] = sc.nextDouble();

            // Acumular las temperaturas.
            suma += temperaturas[i];
        }

        // Calcular el promedio general.
        double promedioGeneral = suma / 9;

        // Calcular los promedios de tres días consecutivos.
        for (int i = 0; i < 7; i++) {
            double promedioMovil = (temperaturas[i] +
                temperaturas[i + 1] + temperaturas[i + 2]) / 3;

            // Mostrar el promedio de cada grupo de días.
            System.out.println("Promedio de los días " +
                (i + 1) + ", " + (i + 2) + ", " + (i + 3) +
                ": " + promedioMovil);

            // Identificar el promedio móvil más alto.
            if (i == 0 || promedioMovil > mayor)
                mayor = promedioMovil;

            // Contar promedios superiores al promedio general.
            if (promedioMovil > promedioGeneral)
                cantidadMayores++;
        }

        // Mostrar los resultados.
        System.out.println("Promedio general: " + promedioGeneral);
        System.out.println("Promedio móvil mayor: " + mayor);
        System.out.println("Promedios superiores al general: " + cantidadMayores);
    }
}
