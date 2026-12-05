// Ejercicio 3 Clasificación de Rendimiento con Recuperación
import java.util.Scanner;

public class RendimientoRecuperacion {
    public static void main(String[] args) {

        // Definir los datos utilizados
        Scanner sc = new Scanner(System.in);
        double nota, asistencia;
        String recuperacion, clasificacion;

        // Leer los valores necesarios
        System.out.println("Ingrese la nota final (0-10):");
        nota = sc.nextDouble();

        System.out.println("Ingrese la asistencia (%):");
        asistencia = sc.nextDouble();

        System.out.println("¿Realizó recuperación? (S/N):");
        recuperacion = sc.next().toUpperCase();

        // Comprobar que las entradas sean válidas
        if (nota < 0 || nota > 10 || asistencia < 0 || asistencia > 100
                || (!recuperacion.equals("S") && !recuperacion.equals("N"))) {

            System.out.println("Datos inválidos");

        } else {

            // Preparar clasificación
            clasificacion = "";

            // Comprobar rendimiento excelente
            if (nota >= 9 && asistencia >= 90) {
                clasificacion = "Excelente";

            // Comprobar rendimiento bueno
            } else if (nota >= 7 && asistencia >= 80) {
                clasificacion = "Bueno";

            // Comprobar rendimiento regular
            } else if (nota >= 6 && asistencia >= 70) {
                clasificacion = "Regular";

            // Comprobar aprobación con recuperación
            } else if (recuperacion.equals("S") && nota >= 5) {
                clasificacion = "Aprobado con recuperación";

            // Clasificar como reprobado
            } else {
                clasificacion = "Reprobado";
            }

            // Presentar el resultado calculado
            System.out.println("Clasificación: " + clasificacion);

            if (clasificacion.equals("Reprobado")) {
                System.out.println("Se recomienda reforzar los contenidos.");
            } else {
                System.out.println("¡Buen trabajo! Continúa así.");
            }
        }

    }
}
