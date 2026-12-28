//Ejercicio 92 SumaFilas
import java.util.Scanner;

public class SumaFilas {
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
                System.out.print("Ingrese elemento: ");
                A[i][j] = leer.nextDouble();
            }
        }

        // Sumar cada fila
        for (int i = 0; i < m; i++) {
            double suma = 0;
            for (int j = 0; j < n; j++) {
                suma += A[i][j];
            }
            System.out.println("Suma de fila " + (i + 1) + ": " + suma);
        }

        leer.close();
    }
}
