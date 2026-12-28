// Ejercicio 95 DiagonalSecundaria
import java.util.Scanner;

public class DiagonalSecundaria {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones
        System.out.print("Ingrese filas: ");
        int m = leer.nextInt();
        System.out.print("Ingrese columnas: ");
        int n = leer.nextInt();

        if (m == n) {
            double[][] A = new double[m][n];

            // Leer matriz
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print("Ingrese elemento: ");
                    A[i][j] = leer.nextDouble();
                }
            }

            // Mostrar diagonal secundaria
            System.out.println("Diagonal secundaria:");
            for (int i = 0; i < m; i++) {
                System.out.println(A[i][n - 1 - i]);
            }
        } else {
            System.out.println("La matriz debe ser cuadrada");
        }

        leer.close();
    }
}
