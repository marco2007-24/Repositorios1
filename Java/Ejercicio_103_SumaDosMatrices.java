//Ejercicio 103 SumaDosMatrices
import java.util.Scanner;

public class SumaDosMatrices {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones
        System.out.print("Ingrese filas: ");
        int m = leer.nextInt();
        System.out.print("Ingrese columnas: ");
        int n = leer.nextInt();

        double[][] A = new double[m][n];
        double[][] B = new double[m][n];
        double[][] R = new double[m][n];

        // Leer primera matriz
        System.out.println("Primera matriz:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = leer.nextDouble();
            }
        }

        // Leer segunda matriz
        System.out.println("Segunda matriz:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                B[i][j] = leer.nextDouble();
            }
        }

        // Sumar matrices
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                R[i][j] = A[i][j] + B[i][j];
            }
        }

        // Mostrar resultado
        System.out.println("Matriz resultante:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(R[i][j] + " ");
            }
            System.out.println();
        }

        leer.close();
    }
}
