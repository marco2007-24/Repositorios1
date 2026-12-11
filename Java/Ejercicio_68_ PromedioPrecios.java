// Ejercicio 68 PromedioPrecios 
import java.util.Scanner;

public class PromedioPrecios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ingresar la cantidad de productos
        System.out.print("Cantidad de productos: ");
        int n = sc.nextInt();

        // Crear el arreglo y el acumulador
        double[] precios = new double[n];
        double suma = 0;

        // Ingresar precios y acumular el total
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el precio: ");
            precios[i] = sc.nextDouble();
            suma = suma + precios[i];
        }

        // Calcular el promedio
        double promedio = suma / n;

        // Mostrar el total y el promedio
        System.out.println("Total: " + suma);
        System.out.println("Promedio: " + promedio);

        sc.close();
    }
}
