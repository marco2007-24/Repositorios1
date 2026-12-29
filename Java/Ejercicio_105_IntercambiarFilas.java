//Ejercicio 105 IntercambiarFilas
import java.util.Scanner;

public class IntercambiarFilas {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones
        System.out.print("Ingrese filas: ");
        int m = leer.nextInt();
        System.out.print("Ingrese columnas: ");
        int n = leer.nextInt();

        double[][] A = new double[m][n];

        // Leer matriz
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = leer.nextDouble();
            }
        }

        // Leer filas que se intercambiarán
        System.out.print("Ingrese primera fila: ");
        int f1 = leer.nextInt() - 1;
        System.out.print("Ingrese segunda fila: ");
        int f2 = leer.nextInt() - 1;

        // Intercambiar filas
        for (int j = 0; j < n; j++) {
            double aux = A[f1][j];
            A[f1][j] = A[f2][j];
            A[f2][j] = aux;
        }

        // Mostrar matriz resultante
        System.out.println("Matriz resultante:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }

        leer.close();
    }
}
