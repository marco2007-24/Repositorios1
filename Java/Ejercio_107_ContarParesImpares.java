// Ejercicio 107 ContarParesImpares
import java.util.Scanner;

public class ContarParesImpares {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones
        System.out.print("Ingrese filas: ");
        int m = leer.nextInt();
        System.out.print("Ingrese columnas: ");
        int n = leer.nextInt();

        int[][] A = new int[m][n];
        int pares = 0;
        int impares = 0;

        // Leer matriz y contar pares e impares
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("Ingrese número entero: ");
                A[i][j] = leer.nextInt();

                if (A[i][j] % 2 == 0) {
                    pares++;
                } else {
                    impares++;
                }
            }
        }

        // Mostrar resultados
        System.out.println("Cantidad de pares: " + pares);
        System.out.println("Cantidad de impares: " + impares);

        leer.close();
    }
}
