// Ejercicio 83 BuscarNumero
import java.util.Scanner;

public class  BuscarNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y el contador.
        int[] numeros = new int[12];
        int contador = 0;

        // Ingresar los doce números.
        for (int i = 0; i < 12; i++) {
            System.out.print("Ingrese número: ");
            numeros[i] = sc.nextInt();
        }

        // Solicitar el número que se desea buscar.
        System.out.print("Número a buscar: ");
        int buscado = sc.nextInt();

        // Recorrer el arreglo para encontrar coincidencias.
        for (int i = 0; i < 12; i++) {
            if (numeros[i] == buscado) {
                contador++;

                // Mostrar cada posición encontrada.
                System.out.println("Posición: " + (i + 1));
            }
        }

        // Comprobar si existe y calcular el porcentaje.
        if (contador == 0) {
            System.out.println("El número no existe");
        } else {
            double porcentaje = contador * 100.0 / 12;

            // Mostrar los resultados.
            System.out.println("Cantidad: " + contador);
            System.out.println("Porcentaje: " + porcentaje + "%");
        }
    }
}
