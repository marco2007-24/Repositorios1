//Ejercicio 76 Recuperacion
import java.util.Scanner;

public class  Recuperacion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        double[] notas = new double[15];
        double suma = 0;
        int recuperan = 0;
        int aprobados = 0;

        // Ingresar y validar las quince notas.
        for (int i = 0; i < 15; i++) {
            System.out.print("Ingrese nota: ");
            notas[i] = sc.nextDouble();

            while (notas[i] < 0 || notas[i] > 10) {
                System.out.print("Ingrese entre 0 y 10: ");
                notas[i] = sc.nextDouble();
            }

            // Acumular las notas iniciales.
            suma += notas[i];
        }

        // Calcular el promedio inicial.
        double promedioInicial = suma / 15;

        // Identificar estudiantes que necesitan recuperación.
        for (int i = 0; i < 15; i++) {
            if (notas[i] < 7) {
                recuperan++;

                // Ingresar y validar la nueva nota.
                System.out.print("Ingrese nueva nota: ");
                double nueva = sc.nextDouble();

                while (nueva < 0 || nueva > 10) {
                    System.out.print("Ingrese entre 0 y 10: ");
                    nueva = sc.nextDouble();
                }

                // Reemplazar la nota si la nueva es mayor.
                if (nueva > notas[i])
                    notas[i] = nueva;
            }
        }

        // Reiniciar la suma para calcular el promedio final.
        suma = 0;

        // Calcular el promedio final y contar aprobados.
        for (double n : notas) {
            suma += n;
            if (n >= 7)
                aprobados++;
        }

        // Mostrar los resultados.
        System.out.println("Promedio inicial: " + promedioInicial);
        System.out.println("Recuperan: " + recuperan);
        System.out.println("Promedio final: " + suma / 15);
        System.out.println("Aprobados: " + aprobados);
    }
}
