// Ejercicio 78 Edades
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        int[] edades = new int[20];
        int suma = 0, menores = 0, entre = 0, mayores = 0;

        // Ingresar y validar las veinte edades.
        for (int i = 0; i < 20; i++) {
            System.out.print("Ingrese edad: ");
            edades[i] = sc.nextInt();

            while (edades[i] < 15 || edades[i] > 40) {
                System.out.print("Ingrese entre 15 y 40: ");
                edades[i] = sc.nextInt();
            }

            // Acumular las edades.
            suma += edades[i];

            // Clasificar las edades por rangos.
            if (edades[i] < 18)
                menores++;
            else if (edades[i] <= 25)
                entre++;
            else
                mayores++;
        }

        // Calcular el promedio.
        double promedio = suma / 20.0;

        // Buscar la edad que más se repite.
        int moda = edades[0];
        int frecuenciaMayor = 0;

        for (int i = 0; i < 20; i++) {
            int frecuencia = 0;

            for (int j = 0; j < 20; j++) {
                if (edades[i] == edades[j])
                    frecuencia++;
            }

            if (frecuencia > frecuenciaMayor) {
                frecuenciaMayor = frecuencia;
                moda = edades[i];
            }
        }

        // Mostrar los resultados.
        System.out.println("Promedio: " + promedio);
        System.out.println("Menores de 18: " + menores);
        System.out.println("Entre 18 y 25: " + entre);
        System.out.println("Mayores de 25: " + mayores);
        System.out.println("Edad más frecuente: " + moda);
    }
}
