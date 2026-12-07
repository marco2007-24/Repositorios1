// Ejericio 66 Primos y Suma de Serie

import java.util.Scanner;

public class PrimosYSuma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        // Validación de entrada
        do {
            System.out.print("Ingrese límite N (>=2): ");
            n = sc.nextInt();
            if (n < 2) System.out.println("Valor inválido");
        } while (n < 2);

        // Asignar valores iniciales
        int contPrimos = 0;
        int suma = 0;

        // Bucle para encontrar primos
        for (int i = 2; i <= n; i++) {
            boolean esPrimo = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo) contPrimos++;
            suma += i;
        }

        // Presentar resultados
        System.out.println("Cantidad de primos: " + contPrimos);
        System.out.println("Suma de la serie 2 a N: " + suma);
        sc.close();
    }
}
