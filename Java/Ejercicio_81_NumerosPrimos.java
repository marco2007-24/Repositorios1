// Ejercicio 81 NumerosPrimos
import java.util.Scanner;

public class NumerosPrimos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        int[] numeros = new int[10];
        int cantidadPrimos = 0, sumaPrimos = 0;

        // Ingresar diez números positivos.
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese número positivo: ");
            numeros[i] = sc.nextInt();

            while (numeros[i] <= 0) {
                System.out.print("Ingrese un número mayor que cero: ");
                numeros[i] = sc.nextInt();
            }
        }

        // Revisar cada número del arreglo.
        for (int i = 0; i < 10; i++) {
            int n = numeros[i];
            boolean primo = true;

            // Los números menores que 2 no son primos.
            if (n < 2) {
                primo = false;
            } else {
                // Comprobar si tiene divisores.
                for (int j = 2; j < n; j++) {
                    if (n % j == 0) {
                        primo = false;
                        break;
                    }
                }
            }

            // Contar y sumar los números primos.
            if (primo) {
                cantidadPrimos++;
                sumaPrimos += n;
                System.out.println("Primo: " + n + " Posición: " + (i + 1));
            }
        }

        // Indicar si la mayoría son primos.
        if (cantidadPrimos > 5)
            System.out.println("La mayoría son primos");
        else
            System.out.println("La mayoría no son primos");

        // Mostrar la cantidad y suma de primos.
        System.out.println("Cantidad de primos: " + cantidadPrimos);
        System.out.println("Suma de primos: " + sumaPrimos);
    }
}
