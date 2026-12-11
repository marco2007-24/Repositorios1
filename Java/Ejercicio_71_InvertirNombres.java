// Ejercicio 71  InvertirNombres
import java.util.Scanner;

public class InvertirNombres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ingresar la cantidad de estudiantes
        System.out.print("Cantidad de estudiantes: ");
        int n = sc.nextInt();
        sc.nextLine();

        // Crear un arreglo para almacenar los nombres
        String[] nombres = new String[n];

        // Ingresar los nombres de los estudiantes
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese el nombre: ");
            nombres[i] = sc.nextLine();
        }

        // Mostrar los nombres en orden inverso
        System.out.println("Nombres en orden inverso:");

        for (int i = n - 1; i >= 0; i--) {
            System.out.println(nombres[i]);
        }

        sc.close();
    }
}
