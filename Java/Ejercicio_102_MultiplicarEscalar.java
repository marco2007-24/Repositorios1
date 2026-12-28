//Ejercicio 102 MultiplicarEscalar
import java.util.Scanner;

public class MultiplicarEscalar {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones y escalar
        System.out.print("Ingrese filas: ");
        int m = leer.nextInt();
        System.out.print("Ingrese columnas: ");
        int n = leer.nextInt();
        System.out.print("Ingrese escalar: ");
        double escalar = leer.nextDouble();

        double[][] A = new double[m][n];
        double[][] R = new double[m][n];

        // Leer matriz
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = leer.nextDouble();
            }
        }

        // Multiplicar por escalar
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                R[i][j] = A[i][j] * escalar;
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
