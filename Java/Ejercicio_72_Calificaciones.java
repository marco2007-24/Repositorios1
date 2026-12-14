// Ejercicio 72 Calificaciones 
import java.util.Scanner;

public class Calificaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        double[] notas = new double[12];
        double suma = 0, mayor = 0, menor = 0;
        int aprobados = 0, reprobados = 0;
        int posMayor = 0, posMenor = 0;

        // Ingresar y validar las notas.
        for (int i = 0; i < 12; i++) {
            System.out.print("Ingrese nota: ");
            notas[i] = sc.nextDouble();

            while (notas[i] < 0 || notas[i] > 10) {
                System.out.print("Ingrese entre 0 y 10: ");
                notas[i] = sc.nextDouble();
            }

            // Acumular las notas.
            suma += notas[i];

            // Contar aprobados y reprobados.
            if (notas[i] >= 7)
                aprobados++;
            else
                reprobados++;

            // Identificar la nota mayor y menor.
            if (i == 0 || notas[i] > mayor) {
                mayor = notas[i];
                posMayor = i + 1;
            }

            if (i == 0 || notas[i] < menor) {
                menor = notas[i];
                posMenor = i + 1;
            }
        }

        // Calcular el promedio y clasificar el rendimiento.
        double promedio = suma / 12;

        String nivel = promedio >= 9 ? "Excelente" :
                       promedio >= 7 ? "Bueno" :
                       promedio >= 5 ? "Regular" : "Deficiente";

        // Mostrar los resultados.
        System.out.println("Promedio: " + promedio);
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Reprobados: " + reprobados);
        System.out.println("Mayor: " + mayor + " Posición: " + posMayor);
        System.out.println("Menor: " + menor + " Posición: " + posMenor);
        System.out.println("Nivel: " + nivel);
    }
}
