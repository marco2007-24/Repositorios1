// Ejercicio 97 MaximoMatriz
import java.util.Scanner;

public class MaximoMatriz {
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

        // Inicializar máximo y posición
        double maximo = A[0][0];
        int filaMax = 0;
        int colMax = 0;

        // Buscar el mayor
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (A[i][j] > maximo) {
                    maximo = A[i][j];
                    filaMax = i;
                    colMax = j;
                }
            }
        }

        // Mostrar resultados
        System.out.println("Máximo: " + maximo);
        System.out.println("Fila: " + (filaMax + 1));
        System.out.println("Columna: " + (colMax + 1));

        leer.close();
    }
}
