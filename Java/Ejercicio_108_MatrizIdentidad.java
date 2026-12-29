// Ejercicio 108 MatrizIdentidad
import java.util.Scanner;

public class MatrizIdentidad {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer orden de la matriz
        System.out.print("Ingrese orden: ");
        int n = leer.nextInt();

        int[][] A = new int[n][n];

        // Generar matriz identidad
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    A[i][j] = 1;
                } else {
                    A[i][j] = 0;
                }
            }
        }

        // Mostrar matriz identidad
        System.out.println("Matriz identidad:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }

        leer.close();
    }
}
