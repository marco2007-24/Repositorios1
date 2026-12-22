//Ejercicio 89 PromedioActividades
import java.util.Scanner;

public class PromedioActividades {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Crear la matriz
        double[][] aNotas = new double[5][6];

        // Ingresar las notas
        System.out.println("Ingrese las notas");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                aNotas[i][j] = leer.nextDouble();
            }
        }

        // Calcular el promedio de cada actividad
        for (int j = 0; j < 6; j++) {
            double suma = 0;

            for (int i = 0; i < 5; i++) {
                suma = suma + aNotas[i][j];
            }

            double promedio = suma / 5;

            // Mostrar el promedio de la actividad
            System.out.println("Actividad " + (j + 1)
                               + ": " + promedio);
        }
    }
}
