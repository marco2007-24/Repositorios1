// Ejercicio 70 NotasSobrePromedio
import java.util.Scanner;

public class NotasSobrePromedio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ingresar la cantidad de estudiantes
        System.out.print("Cantidad de estudiantes: ");
        int n = sc.nextInt();

        // Crear el arreglo y las variables
        double[] notas = new double[n];
        double suma = 0;
        int contador = 0;

        // Ingresar las notas y acumular la suma
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota: ");
            notas[i] = sc.nextDouble();
            suma = suma + notas[i];
        }

        // Calcular el promedio del grupo
        double promedio = suma / n;

        // Contar las notas que superan el promedio
        for (int i = 0; i < n; i++) {
            if (notas[i] > promedio) {
                contador++;
            }
        }

        // Mostrar el promedio y la cantidad de notas superiores
        System.out.println("Promedio: " + promedio);
        System.out.println("Notas por encima del promedio: " + contador);

        sc.close();
    }
}
