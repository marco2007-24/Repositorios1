// Ejercicio 79  Asistencia
import java.util.Scanner;

public class  Asistencia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        int[] asistencias = new int[10];
        int suma = 0, perfectas = 0, faltas = 0;
        int mayor = 0, menor = 0;
        int posMayor = 0, posMenor = 0;

        // Ingresar y validar las asistencias.
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese asistencias (0 a 5): ");
            asistencias[i] = sc.nextInt();

            while (asistencias[i] < 0 || asistencias[i] > 5) {
                System.out.print("Ingrese entre 0 y 5: ");
                asistencias[i] = sc.nextInt();
            }

            // Acumular las asistencias.
            suma += asistencias[i];

            // Contar asistencia perfecta y más de dos faltas.
            if (asistencias[i] == 5)
                perfectas++;

            if (asistencias[i] < 3)
                faltas++;

            // Identificar la mayor y menor asistencia.
            if (i == 0 || asistencias[i] > mayor) {
                mayor = asistencias[i];
                posMayor = i + 1;
            }

            if (i == 0 || asistencias[i] < menor) {
                menor = asistencias[i];
                posMenor = i + 1;
            }
        }

        // Calcular el promedio y porcentaje.
        double promedio = suma / 10.0;
        double porcentaje = promedio * 100 / 5;

        // Mostrar los resultados.
        System.out.println("Promedio: " + promedio);
        System.out.println("Porcentaje: " + porcentaje + "%");
        System.out.println("Asistencia perfecta: " + perfectas);
        System.out.println("Faltaron más de dos días: " + faltas);
        System.out.println("Mayor: " + mayor + " Estudiante: " + posMayor);
        System.out.println("Menor: " + menor + " Estudiante: " + posMenor);

        // Mostrar advertencia si el porcentaje es menor al 70 %.
        if (porcentaje < 70)
            System.out.println("Promedio de asistencia bajo");
    }
}
