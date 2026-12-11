// Ejercicio 64 de Notas de un Grupo 
import java.util.Scanner;

public class RegistroNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double suma = 0.0;
        int total = 0;
        int aprobados = 0;
        int recuperacion = 0;

        // Entrada con centinela
        System.out.print("Ingrese nota (0-10, -1 para terminar): ");
        double nota = sc.nextDouble();

        while (nota != -1) {

            // Verificar si la nota es válida
            if (nota >= 0 && nota <= 10) {
                suma += nota;
                total++;

                // Clasificar las notas
                if (nota >= 7) {
                    aprobados++;
                } else if (nota >= 5) {
                    recuperacion++;
                }

            } else {
                System.out.println("Nota inválida, ignorada");
            }

            // Solicitar la siguiente nota
            System.out.print("Ingrese nota (0-10, -1 para terminar): ");
            nota = sc.nextDouble();
        }

        // Mostrar resultados
        if (total > 0) {
            System.out.printf("Promedio: %.2f%n", suma / total);
            System.out.println("Total estudiantes: " + total);
            System.out.println("Aprobados: " + aprobados);
            System.out.println("Necesitan recuperación: " + recuperacion);
        } else {
            System.out.println("No se ingresaron notas válidas");
        }

        sc.close();
    }
}


