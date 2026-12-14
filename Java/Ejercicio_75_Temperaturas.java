// Ejercicio 75 Temperaturas
import java.util.Scanner;

public class Temperaturas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        double[] t = new double[10];
        double suma = 0, mayor = 0, menor = 0;
        int diaMayor = 0, diaMenor = 0;
        int sobre25 = 0;

        // Ingresar las diez temperaturas.
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese temperatura: ");
            t[i] = sc.nextDouble();

            // Acumular las temperaturas.
            suma += t[i];

            // Identificar la mayor y menor temperatura.
            if (i == 0 || t[i] > mayor) {
                mayor = t[i];
                diaMayor = i + 1;
            }

            if (i == 0 || t[i] < menor) {
                menor = t[i];
                diaMenor = i + 1;
            }

            // Contar temperaturas superiores a 25.
            if (t[i] > 25)
                sobre25++;
        }

        // Calcular el promedio general.
        double promedio = suma / 10;

        // Clasificar el clima.
        String clima = promedio > 25 ? "Caluroso" :
                       promedio >= 20 ? "Templado" : "Fresco";

        // Mostrar los resultados.
        System.out.println("Promedio: " + promedio);
        System.out.println("Mayor: " + mayor + " Día: " + diaMayor);
        System.out.println("Menor: " + menor + " Día: " + diaMenor);
        System.out.println("Días sobre 25: " + sobre25);
        System.out.println("Clima: " + clima);
    }
}
