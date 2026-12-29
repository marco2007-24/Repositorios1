//Ejercicio 106 IntercambiarColumnas
import java.util.Scanner;

public class IntercambiarColumnas {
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

        // Leer columnas que se intercambiarán
        System.out.print("Ingrese primera columna: ");
        int c1 = leer.nextInt() - 1;
        System.out.print("Ingrese segunda columna: ");
        int c2 = leer.nextInt() - 1;

        // Intercambiar columnas
        for (int i = 0; i < m; i++) {
            double aux = A[i][c1];
            A[i][c1] = A[i][c2];
            A[i][c2] = aux;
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
