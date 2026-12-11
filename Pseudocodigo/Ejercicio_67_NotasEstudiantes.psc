//Ejercicio 67 Notas de Estudiantes
Algoritmo NotasEstudiantes
  Inicio
        Definir notas Como Real
        notas[6]
    
        // Ingresar las notas de los 6 estudiantes
        Para i = 1 Hasta 6 Hacer
            Escribir "Ingrese la nota: "
            Leer notas[i]
        FinPara
    
        // Verificar quién aprobó y quién reprobó
        Para i = 1 Hasta 6 Hacer
            Si notas[i] >= 7 Entonces
                Escribir "Estudiante ", i, " aprobó"
            Sino
                Escribir "Estudiante ", i, " reprobó"
            FinSi
        FinPara
 Fin
