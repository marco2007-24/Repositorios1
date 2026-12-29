//Ejercicio 109 RotarMatriz
import java.util.Scanner;

public class RotarMatriz {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones
        System.out.print("Ingrese filas: ");
        int m = leer.nextInt();
        System.out.print("Ingrese columnas: ");
        int n = leer.nextInt();

        // Validar matriz cuadrada
        if (m == n) {
            double[][] A = new double[m][n];
            double[][] R = new double[m][n];

            // Leer matriz original
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print("Ingrese elemento: ");
                    A[i][j] = leer.nextDouble();
                }
            }

            // Rotar matriz 90 grados horario
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    R[j][n - 1 - i] = A[i][j];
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

            // Mostrar matriz rotada
            System.out.println("Matriz rotada:");
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(R[i][j] + " ");
                }
                System.out.println();
            }
        } else {
            System.out.println("La matriz debe ser cuadrada");
        }

        leer.close();
    }
}
