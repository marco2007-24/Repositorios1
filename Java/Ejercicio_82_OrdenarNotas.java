//Ejercicio 82 OrdenarNotas
import java.util.Scanner;

public class OrdenarNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo de notas.
        double[] notas = new double[8];

        // Ingresar las ocho notas.
        for (int i = 0; i < 8; i++) {
            System.out.print("Ingrese nota: ");
            notas[i] = sc.nextDouble();
        }

        // Ordenar las notas de menor a mayor usando burbuja.
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7 - i; j++) {
                if (notas[j] > notas[j + 1]) {
                    double aux = notas[j];
                    notas[j] = notas[j + 1];
                    notas[j + 1] = aux;
                }
            }
        }

        // Calcular la mediana con las dos notas centrales.
        double mediana = (notas[3] + notas[4]) / 2;

        // Calcular la diferencia entre la nota mayor y menor.
        double diferencia = notas[7] - notas[0];

        // Mostrar el arreglo ordenado y los resultados.
        for (int i = 0; i < 8; i++) {
            System.out.println(notas[i]);
        }

        System.out.println("Mediana: " + mediana);
        System.out.println("Nota menor: " + notas[0]);
        System.out.println("Nota mayor: " + notas[7]);
        System.out.println("Diferencia: " + diferencia);
    }
}
