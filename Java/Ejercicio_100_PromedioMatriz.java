// Ejercicio 100 PromedioMatriz
import java.util.Scanner;

public class PromedioMatriz {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones
        System.out.print("Ingrese filas: ");
        int m = leer.nextInt();
        System.out.print("Ingrese columnas: ");
        int n = leer.nextInt();

        double[][] A = new double[m][n];
        double suma = 0;

        // Leer y sumar elementos
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = leer.nextDouble();
                suma += A[i][j];
            }
        }

        // Calcular promedio
        double promedio = suma / (m * n);

        // Mostrar con dos decimales
        System.out.printf("Promedio: %.2f%n", promedio);

        leer.close();
    }
}
