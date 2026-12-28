//Ejercicio 96 SumaDiagonal
import java.util.Scanner;

public class SumaDiagonal {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones
        System.out.print("Ingrese filas: ");
        int m = leer.nextInt();
        System.out.print("Ingrese columnas: ");
        int n = leer.nextInt();

        if (m == n) {
            double[][] A = new double[m][n];
            double suma = 0;

            // Leer matriz
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    A[i][j] = leer.nextDouble();
                }
            }

            // Sumar diagonal principal
            for (int i = 0; i < m; i++) {
                suma += A[i][i];
            }

            System.out.println("Suma diagonal: " + suma);
        } else {
            System.out.println("La matriz debe ser cuadrada");
        }

        leer.close();
    }
}
