// Ejercicio 91 SumaMatriz
import java.util.Scanner;

public class SumaMatriz {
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
                System.out.print("Ingrese elemento: ");
                A[i][j] = leer.nextDouble();
                suma += A[i][j];
            }
        }

        // Mostrar suma
        System.out.println("La suma total es: " + suma);

        leer.close();
    }
}
