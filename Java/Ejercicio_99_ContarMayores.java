// Ejercicio 99 ContarMayores
import java.util.Scanner;

public class ContarMayores {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Leer dimensiones y referencia
        System.out.print("Ingrese filas: ");
        int m = leer.nextInt();
        System.out.print("Ingrese columnas: ");
        int n = leer.nextInt();
        System.out.print("Ingrese valor de referencia: ");
        double referencia = leer.nextDouble();

        double[][] A = new double[m][n];
        int contador = 0;

        // Leer matriz y contar mayores
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = leer.nextDouble();

                if (A[i][j] > referencia) {
                    contador++;
                }
            }
        }

        // Mostrar cantidad
        System.out.println("Cantidad de elementos mayores: " + contador);

        leer.close();
    }
}
