// Ejercicio 98 MinimoMatriz
import java.util.Scanner;

public class MinimoMatriz {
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

        // Inicializar mínimo
        double minimo = A[0][0];
        int filaMin = 0;
        int colMin = 0;

        // Buscar el menor
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (A[i][j] < minimo) {
                    minimo = A[i][j];
                    filaMin = i;
                    colMin = j;
                }
            }
        }

        // Mostrar resultado
        System.out.println("Mínimo: " + minimo);
        System.out.println("Fila: " + (filaMin + 1));
        System.out.println("Columna: " + (colMin + 1));

        leer.close();
    }
}
