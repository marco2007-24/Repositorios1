// Ejercicio 104Ejercicio 104 MultiplicacionMatrices
import java.util.Scanner;

public class MultiplicacionMatrices {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones de A
        System.out.print("Filas de A: ");
        int m = leer.nextInt();
        System.out.print("Columnas de A: ");
        int n = leer.nextInt();

        // Leer dimensiones de B
        System.out.print("Filas de B: ");
        int p = leer.nextInt();
        System.out.print("Columnas de B: ");
        int q = leer.nextInt();

        // Validar compatibilidad
        if (n == p) {
            double[][] A = new double[m][n];
            double[][] B = new double[p][q];
            double[][] R = new double[m][q];

            // Leer matriz A
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    A[i][j] = leer.nextDouble();
                }
            }

            // Leer matriz B
            for (int i = 0; i < p; i++) {
                for (int j = 0; j < q; j++) {
                    B[i][j] = leer.nextDouble();
                }
            }

            // Multiplicar matrices
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < q; j++) {
                    R[i][j] = 0;

                    for (int k = 0; k < n; k++) {
                        R[i][j] += A[i][k] * B[k][j];
                    }
                }
            }

            // Mostrar resultado
            System.out.println("Matriz resultante:");
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < q; j++) {
                    System.out.print(R[i][j] + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("No se pueden multiplicar");
        }

        leer.close();
    }
}
