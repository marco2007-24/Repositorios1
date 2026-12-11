// Ejercicio 69 NotaMayorMenor
import java.util.Scanner;

public class NotaMayorMenor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crear un arreglo para almacenar 5 notas
        double[] notas = new double[5];

        // Ingresar las notas de los estudiantes
        for (int i = 0; i < 5; i++) {
            System.out.print("Ingrese la nota: ");
            notas[i] = sc.nextDouble();
        }

        // Inicializar la nota mayor y menor
        double mayor = notas[0];
        double menor = notas[0];

        // Comparar las notas para encontrar la mayor y menor
        for (int i = 1; i < 5; i++) {
            if (notas[i] > mayor) {
                mayor = notas[i];
            }

            if (notas[i] < menor) {
                menor = notas[i];
            }
        }

        // Mostrar la nota más alta y la más baja
        System.out.println("Nota más alta: " + mayor);
        System.out.println("Nota más baja: " + menor);

        sc.close();
    }
}
