//Ejercicio 88 PromedioEstudianteMatrix
import java.util.Scanner;

public class PromedioEstudiantes {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        // Crear la matriz
        double[][] aNotas = new double[5][6];

        // Inicializar los acumuladores
        double suma1 = 0, suma2 = 0, suma3 = 0;
        double suma4 = 0, suma5 = 0, SM = 0;

        System.out.println("Ingrese las notas");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                aNotas[i][j] = leer.nextDouble();

                // Sumar las notas de cada estudiante
                if (i == 0) {
                    suma1 = suma1 + aNotas[i][j];
                }

                if (i == 1) {
                    suma2 = suma2 + aNotas[i][j];
                }

                if (i == 2) {
                    suma3 = suma3 + aNotas[i][j];
                }

                if (i == 3) {
                    suma4 = suma4 + aNotas[i][j];
                }

                if (i == 4) {
                    suma5 = suma5 + aNotas[i][j];
                }

                // Sumar todas las notas
                SM = SM + aNotas[i][j];
            }
        }

        // Calcular los promedios individuales
        double prom1 = suma1 / 6;
        double prom2 = suma2 / 6;
        double prom3 = suma3 / 6;
        double prom4 = suma4 / 6;
        double prom5 = suma5 / 6;

        // Calcular el promedio general
        double PM = SM / 30;

        // Mostrar los resultados
        System.out.println("Promedio estudiante 1: " + prom1);
        System.out.println("Promedio estudiante 2: " + prom2);
        System.out.println("Promedio estudiante 3: " + prom3);
        System.out.println("Promedio estudiante 4: " + prom4);
        System.out.println("Promedio estudiante 5: " + prom5);
        System.out.println("Promedio de la matriz: " + PM);
    }
}
