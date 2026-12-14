//Ejercicio 85 CorregirNotas
import java.util.Scanner;

public class  CorregirNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        double[] notas = new double[10];
        int invalidas = 0, correcciones = 0;

        // Ingresar las diez notas sin validación inicial.
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese nota: ");
            notas[i] = sc.nextDouble();

            // Contar las notas que están fuera del rango.
            if (notas[i] < 0 || notas[i] > 10)
                invalidas++;
        }

        // Solicitar corrección solamente de las notas inválidas.
        for (int i = 0; i < 10; i++) {
            if (notas[i] < 0 || notas[i] > 10) {
                System.out.print("Corrija la nota: ");
                notas[i] = sc.nextDouble();

                // Repetir hasta que la nota sea válida.
                while (notas[i] < 0 || notas[i] > 10) {
                    System.out.print("Ingrese entre 0 y 10: ");
                    notas[i] = sc.nextDouble();
                }

                // Contar la nota corregida.
                correcciones++;
            }
        }

        // Calcular el promedio final.
        double suma = 0;
        for (int i = 0; i < 10; i++) {
            suma += notas[i];
        }

        double promedio = suma / 10;

        // Mostrar los resultados.
        System.out.println("Notas inválidas: " + invalidas);
        System.out.println("Correcciones realizadas: " + correcciones);
        System.out.println("Promedio final: " + promedio);
    }
}
