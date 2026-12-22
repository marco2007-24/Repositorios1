//Ejercicio 87 Notas
import java.util.Scanner;

public class Notas {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Crear la matriz de notas
        double[][] aNotas = new double[5][6];

        // Ingresar las notas
        System.out.println("Ingrese las notas");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                aNotas[i][j] = leer.nextDouble();
            }
        }

        // Mostrar las notas ingresadas
        System.out.println("Notas de los estudiantes");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                System.out.print(aNotas[i][j] + " ");
            }
            System.out.println();
        }
    }
}
