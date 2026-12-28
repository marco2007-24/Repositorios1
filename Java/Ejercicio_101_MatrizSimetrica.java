//  Ejercicio 101 MatrizSimetrica
import java.util.Scanner;

public class MatrizSimetrica {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones
        System.out.print("Ingrese filas: ");
        int m = leer.nextInt();
        System.out.print("Ingrese columnas: ");
        int n = leer.nextInt();

        if (m == n) {
            double[][] A = new double[m][n];
            boolean simetrica = true;

            // Leer matriz
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    A[i][j] = leer.nextDouble();
                }
            }

            // Comparar con la transpuesta
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (A[i][j] != A[j][i]) {
                        simetrica = false;
                    }
                }
            }

            // Mostrar resultado
            if (simetrica) {
                System.out.println("La matriz es simétrica");
            } else {
                System.out.println("La matriz no es simétrica");
            }
        } else {
            System.out.println("La matriz debe ser cuadrada");
        }

        leer.close();
    }
}
