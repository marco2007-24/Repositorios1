// Ejercicio 74 Inventario
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        int[] stock = new int[8];
        int total = 0, bajo = 0;
        int mayor = 0, menor = 0;
        int posMayor = 0, posMenor = 0;

        // Ingresar y validar el stock.
        for (int i = 0; i < 8; i++) {
            System.out.print("Ingrese stock: ");
            stock[i] = sc.nextInt();

            while (stock[i] < 0) {
                System.out.print("Ingrese un valor válido: ");
                stock[i] = sc.nextInt();
            }

            // Acumular el stock total.
            total += stock[i];

            // Contar productos con stock bajo.
            if (stock[i] < 5)
                bajo++;

            // Identificar el mayor y menor stock.
            if (i == 0 || stock[i] > mayor) {
                mayor = stock[i];
                posMayor = i + 1;
            }

            if (i == 0 || stock[i] < menor) {
                menor = stock[i];
                posMenor = i + 1;
            }
        }

        // Mostrar las estadísticas del inventario.
        System.out.println("Total: " + total);
        System.out.println("Promedio: " + total / 8.0);
        System.out.println("Stock bajo: " + bajo);
        System.out.println("Mayor: " + mayor + " Producto: " + posMayor);
        System.out.println("Menor: " + menor + " Producto: " + posMenor);

        // Mostrar los productos que necesitan reposición.
        for (int i = 0; i < 8; i++) {
            if (stock[i] < 5)
                System.out.println("Reponer producto " + (i + 1));
        }
    }
}
