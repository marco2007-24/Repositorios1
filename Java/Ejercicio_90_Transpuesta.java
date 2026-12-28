//Ejercicio 90 Transpuesta
import java.util.Scanner;

public class Transpuesta {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones
        System.out.print("Ingrese filas: ");
        int m = leer.nextInt();
        System.out.print("Ingrese columnas: ");
        int n = leer.nextInt();

        double[][] A = new double[m][n];
        double[][] T = new double[n][m];

        // Leer matriz
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Ingrese elemento: ");
                A[i][j] = leer.nextDouble();
            }
        }

        // Calcular transpuesta
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                T[j][i] = A[i][j];
            }
        }

        // Mostrar matriz original
        System.out.println("Matriz original:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }

        // Mostrar matriz transpuesta
        System.out.println("Matriz transpuesta:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(T[i][j] + " ");
            }
            System.out.println();
        }

        leer.close();
    }
}
