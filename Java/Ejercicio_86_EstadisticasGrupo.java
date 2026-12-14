//Ejercicio 86  EstadisticasGrupo
import java.util.Scanner;

public class  EstadisticasGrupo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Declarar el arreglo y las variables.
        double[] notas = new double[10];
        double suma = 0, mayor = 0, menor = 0;
        int aprobados = 0, reprobados = 0;

        // Ingresar y validar las diez notas.
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese nota: ");
            notas[i] = sc.nextDouble();

            while (notas[i] < 0 || notas[i] > 10) {
                System.out.print("Ingrese entre 0 y 10: ");
                notas[i] = sc.nextDouble();
            }

            // Acumular las notas.
            suma += notas[i];

            // Contar aprobados y reprobados.
            if (notas[i] >= 7)
                aprobados++;
            else
                reprobados++;

            // Identificar la nota mayor y menor.
            if (i == 0 || notas[i] > mayor)
                mayor = notas[i];

            if (i == 0 || notas[i] < menor)
                menor = notas[i];
        }

        // Calcular el promedio, rango y porcentaje.
        double promedio = suma / 10;
        double rango = mayor - menor;
        double porcentaje = aprobados * 100.0 / 10;

        // Clasificar el rendimiento del grupo.
        String rendimiento;

        if (porcentaje > 80)
            rendimiento = "Alto";
        else if (porcentaje >= 50)
            rendimiento = "Medio";
        else
            rendimiento = "Bajo";

        // Mostrar el resumen estadístico.
        System.out.println("Promedio: " + promedio);
        System.out.println("Nota máxima: " + mayor);
        System.out.println("Nota mínima: " + menor);
        System.out.println("Rango: " + rango);
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Reprobados: " + reprobados);
        System.out.println("Porcentaje de aprobación: " + porcentaje + "%");
        System.out.println("Rendimiento: " + rendimiento);
    }
}
