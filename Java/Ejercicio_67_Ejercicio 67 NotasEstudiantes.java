//Ejercicio 67 NotasEstudiantes
import java.util.Scanner;

public class NotasEstudiantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Crear un arreglo para almacenar 6 notas
        double[] notas = new double[6];

        // Ingresar las notas de los estudiantes
        for (int i = 0; i < 6; i++) {
            System.out.print("Ingrese la nota: ");
            notas[i] = sc.nextDouble();
        }

        // Verificar quién aprobó y quién reprobó
        for (int i = 0; i < 6; i++) {
            if (notas[i] >= 7) {
                System.out.println("Estudiante " + (i + 1) + " aprobó");
            } else {
                System.out.println("Estudiante " + (i + 1) + " reprobó");
            }
        }

        sc.close();
    }
}
